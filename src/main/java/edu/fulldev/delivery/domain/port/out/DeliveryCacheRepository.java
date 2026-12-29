package edu.fulldev.delivery.domain.port.out;

import edu.fulldev.delivery.domain.model.Delivery;

import java.util.Optional;
import java.util.UUID;

public interface DeliveryCacheRepository {

    Optional<Delivery> findById(UUID id);

    void save(Delivery delivery);

    void evict(UUID id);
}
