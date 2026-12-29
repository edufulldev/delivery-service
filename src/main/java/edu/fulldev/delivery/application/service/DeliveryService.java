package edu.fulldev.delivery.application.service;

import edu.fulldev.delivery.domain.event.DeliveryCacheInvalidatedEvent;
import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.model.DeliveryStatus;
import edu.fulldev.delivery.domain.port.in.DeliveryUseCase;
import edu.fulldev.delivery.domain.port.out.DeliveryCacheRepository;
import edu.fulldev.delivery.domain.port.out.DeliveryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;


import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class DeliveryService implements DeliveryUseCase {

    private final DeliveryRepository repository;
    private static final Logger LOG =
            Logger.getLogger(DeliveryService.class);

    @Inject
    DeliveryCacheRepository cacheRepository;

    @Inject
    Event<DeliveryCacheInvalidatedEvent> cacheInvalidatedEventEvent;

    @Inject
    Event<DeliveryCreatedEvent> deliveryCreatedEvent;

    @Inject
    public DeliveryService(DeliveryRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Delivery create(
            String customerName,
            String origin,
            String destination) {

        Delivery delivery = new Delivery(
                customerName,
                origin,
                destination
        );

        Delivery savedDelivery = repository.save(delivery);

        deliveryCreatedEvent.fire(
                new DeliveryCreatedEvent(
                        UUID.randomUUID(),
                        savedDelivery.getId(),
                        savedDelivery.getCustomerName(),
                        savedDelivery.getOrigin(),
                        savedDelivery.getDestination(),
                        savedDelivery.getStatus(),
                        savedDelivery.getCreatedAt()
                )
        );

        return savedDelivery;
    }

    @Override
    public Delivery findById(UUID id) {

        try {
            Optional<Delivery> cached = cacheRepository.findById(id);

            if(cached.isPresent()) {
                LOG.infof("Cache HIT: %s", id);
                return cached.get();
            }
        } catch (RuntimeException e) {
            LOG.warnf(e, "Redis unavailable: %s", id);
        }
        LOG.infof("Cache MISS: %s", id);

        Delivery delivery = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Delivery not found: " + id));

        try {
            cacheRepository.save(delivery);
        } catch (RuntimeException e) {
            LOG.warnf(e, "Error saving delivery to cache: %s", id);
        }
        return delivery;
    }

    @Override
    public List<Delivery> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional
    public Delivery updateStatus(UUID id, DeliveryStatus status) {

       Delivery delivery = repository.findById(id)
               .orElseThrow(() -> new NoSuchElementException("Delivery not found: " + id));

       delivery.updateStatus(status);

        Delivery updatedDelivery = repository.save(delivery);

        cacheInvalidatedEventEvent.fire(new DeliveryCacheInvalidatedEvent(id));

        return updatedDelivery;
    }

    @Override
    @Transactional
    public void delete(UUID id) {

        repository.findById(id).orElseThrow(() -> new NoSuchElementException("Delivery not found: " + id));
        repository.deleteById(id);

        cacheInvalidatedEventEvent.fire(new DeliveryCacheInvalidatedEvent(id));
    }
}
