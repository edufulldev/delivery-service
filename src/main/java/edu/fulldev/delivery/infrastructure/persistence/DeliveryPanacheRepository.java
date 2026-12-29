package edu.fulldev.delivery.infrastructure.persistence;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

@ApplicationScoped
public class DeliveryPanacheRepository implements PanacheRepositoryBase<DeliveryEntity, UUID> {
}
