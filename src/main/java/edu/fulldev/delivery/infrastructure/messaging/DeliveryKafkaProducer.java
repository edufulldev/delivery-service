package edu.fulldev.delivery.infrastructure.messaging;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.port.out.DeliveryEventPublisher;

import io.smallrye.reactive.messaging.kafka.Record;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.jboss.logging.Logger;

import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class DeliveryKafkaProducer implements DeliveryEventPublisher {

    private static final Logger LOG =
            Logger.getLogger(DeliveryKafkaProducer.class);

    @Inject
    @Channel("delivery-created-out")
    Emitter<Record<String, DeliveryCreatedEvent>> emitter;

    @Override
    public CompletionStage<Void> publish(DeliveryCreatedEvent event) {

        return emitter.send(
                Record.of(event.deliveryId().toString(), event)
        ).whenComplete((result, error) -> {
            if (error != null) {
                LOG.errorf(error,
                        "Error publishing event: %s", event.eventId());
            } else {
                LOG.infof(
                        "Event published successfully: %s", event.eventId());
            }
        });
    }
}