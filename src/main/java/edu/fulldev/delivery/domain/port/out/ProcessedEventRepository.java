package edu.fulldev.delivery.domain.port.out;

import java.util.UUID;

public interface ProcessedEventRepository {

    boolean register(UUID eventId, UUID deliveryId);
}
