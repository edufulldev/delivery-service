package edu.fulldev.delivery.domain.event;

import java.util.UUID;

public record DeliveryCacheInvalidatedEvent(UUID deliveryId) {
}
