package edu.fulldev.delivery.domain.port.out;

import edu.fulldev.delivery.domain.model.Delivery;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeliveryRepository {

    Delivery save(Delivery delivery);

    Optional<Delivery> findById(UUID id);

    List<Delivery> findAll();

    void deleteById(UUID id);
}
