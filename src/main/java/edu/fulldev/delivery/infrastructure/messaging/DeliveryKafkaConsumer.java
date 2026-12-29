package edu.fulldev.delivery.infrastructure.messaging;

import tools.jackson.databind.ObjectMapper;

import edu.fulldev.delivery.application.service.DeliveryEventService;
import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.faulttolerance.Retry;

import io.smallrye.faulttolerance.api.ExponentialBackoff;
import io.smallrye.reactive.messaging.annotations.Blocking;

@ApplicationScoped
public class DeliveryKafkaConsumer {

    @Inject
    ObjectMapper objectMapper;

    @Inject
    DeliveryEventService deliveryEventService;

    @Incoming("delivery-created-in")
    @Blocking
    @Retry(
            maxRetries = 3,
            delay = 1000,
            jitter = 0
    )
    @ExponentialBackoff(
            factor = 2,
            maxDelay = 10000
    )
    public void consume(String message) throws Exception {

        DeliveryCreatedEvent event = objectMapper.readValue(
                message,
                DeliveryCreatedEvent.class
        );

        deliveryEventService.process(event);
    }
}