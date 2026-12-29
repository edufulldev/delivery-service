package edu.fulldev.delivery.infrastructure.rest;

import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.model.DeliveryStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record DeliveryResponse(

        UUID id,
        String customerName,
        String origin,
        String destination,
        DeliveryStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static DeliveryResponse fromDomain(Delivery delivery) {

        return new DeliveryResponse(
                delivery.getId(),
                delivery.getCustomerName(),
                delivery.getOrigin(),
                delivery.getDestination(),
                delivery.getStatus(),
                delivery.getCreatedAt(),
                delivery.getUpdatedAt()
        );
    }
}
