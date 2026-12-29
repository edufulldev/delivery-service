package edu.fulldev.delivery.domain.port.in;

import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.model.DeliveryStatus;

import java.util.List;
import java.util.UUID;

public interface DeliveryUseCase {

    Delivery create(String customerName, String origin, String destination);
    Delivery findById(UUID id);

    List<Delivery> findAll();

    Delivery updateStatus(UUID id, DeliveryStatus status);

    void delete(UUID id);
}
