package edu.fulldev.delivery.domain.event;

import edu.fulldev.delivery.domain.model.DeliveryStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record DeliveryCreatedEvent(

        UUID eventId,
        UUID deliveryId,
        String customerName,
        String origin,
        String destination,
        DeliveryStatus status,
        LocalDateTime occurredAt
) {
}
