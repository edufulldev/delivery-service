package edu.fulldev.delivery.infrastructure.document;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.port.out.DeliveryEventHistoryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

@ApplicationScoped
public class eliveryEventHistoryRepositoryAdapter implements DeliveryEventHistoryRepository {

    private final DeliveryEventMongoRepository repository;

    @Inject
    public eliveryEventHistoryRepositoryAdapter(DeliveryEventMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(Transactional.TxType.NOT_SUPPORTED)
    public void save(DeliveryCreatedEvent event) {

        DeliveryEventDocument document = new DeliveryEventDocument();

        document.eventId = event.eventId().toString();
        document.deliveryId = event.deliveryId().toString();
        document.eventType = "DELIVERY_CREATED";
        document.customerName = event.customerName();
        document.origin = event.origin();
        document.destination = event.destination();
        document.status = event.status().name();
        document.occurredAt = event.occurredAt();
        document.processedAt = LocalDateTime.now();

        repository.persistOrUpdate(document);
    }
}
