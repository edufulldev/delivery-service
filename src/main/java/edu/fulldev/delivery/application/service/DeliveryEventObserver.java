package edu.fulldev.delivery.application.service;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.port.out.DeliveryEventPublisher;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;

@ApplicationScoped
public class DeliveryEventObserver {

    private final DeliveryEventPublisher publisher;

    public DeliveryEventObserver(DeliveryEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void onDeliveryCreated(
            @Observes(during = TransactionPhase.AFTER_SUCCESS)
            DeliveryCreatedEvent event) {

        publisher.publish(event);
    }
}
