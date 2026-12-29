package edu.fulldev.delivery.domain.port.out;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;

public interface DeliveryEventHistoryRepository {

    void save(DeliveryCreatedEvent event);
}
