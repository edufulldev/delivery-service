package edu.fulldev.delivery.infrastructure.persistence;

import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.port.out.DeliveryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class DeliveryRepositoryAdapter implements DeliveryRepository {

    private final DeliveryPanacheRepository repository;
    private final DeliveryMapper mapper;

    @Inject
    public DeliveryRepositoryAdapter(DeliveryPanacheRepository repository, DeliveryMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Delivery save(Delivery delivery) {

        DeliveryEntity entity = repository.findById(delivery.getId());

        if (entity == null) {
            entity = mapper.toEntity(delivery);
            repository.persist(entity);
        } else {
            entity.customerName = delivery.getCustomerName();
            entity.origin = delivery.getOrigin();
            entity.destination = delivery.getDestination();
            entity.status = delivery.getStatus();
            entity.updatedAt = delivery.getUpdatedAt();
        }

        return mapper.toDomain(entity);
    }

    @Override
    public Optional<Delivery> findById(UUID id) {

        return repository.findByIdOptional(id).map(mapper::toDomain);
    }

    @Override
    public List<Delivery> findAll() {

        return repository.listAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {

        repository.deleteById(id);
    }
}
