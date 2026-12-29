package edu.fulldev.delivery.domain.port.out;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;

import java.util.concurrent.CompletionStage;

public interface DeliveryEventPublisher {

    CompletionStage<Void> publish(DeliveryCreatedEvent event);
}
