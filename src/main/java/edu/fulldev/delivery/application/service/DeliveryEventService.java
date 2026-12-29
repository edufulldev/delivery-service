package edu.fulldev.delivery.application.service;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.port.out.ProcessedEventRepository;
import edu.fulldev.delivery.domain.port.out.DeliveryEventHistoryRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.jboss.logging.Logger;

@ApplicationScoped
public class DeliveryEventService {

    private static final Logger LOG =
            Logger.getLogger(DeliveryEventService.class);

    private final ProcessedEventRepository repository;
    private final DeliveryEventHistoryRepository historyRepository;

    @Inject
    public DeliveryEventService(
            ProcessedEventRepository repository,
            DeliveryEventHistoryRepository historyRepository) {

        this.repository = repository;
        this.historyRepository = historyRepository;
    }

    @Transactional
    public void process(DeliveryCreatedEvent event) {

        boolean registered = repository.register(
                event.eventId(),
                event.deliveryId()
        );

        if (!registered) {
            LOG.warnf(
                    "Duplicate event ignored: %s",
                    event.eventId()
            );
            return;
        }

        historyRepository.save(event);

        LOG.infof(
                "Event processed: %s | Delivery: %s | Status: %s",
                event.eventId(),
                event.deliveryId(),
                event.status()
        );
    }
}