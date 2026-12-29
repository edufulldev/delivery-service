package edu.fulldev.delivery.infrastructure.persistence;

import edu.fulldev.delivery.domain.model.Delivery;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DeliveryMapper {

    public DeliveryEntity toEntity(Delivery delivery) {

        DeliveryEntity entity = new DeliveryEntity();

        entity.id = delivery.getId();
        entity.customerName = delivery.getCustomerName();
        entity.origin = delivery.getOrigin();
        entity.destination = delivery.getDestination();
        entity.status = delivery.getStatus();
        entity.createdAt = delivery.getCreatedAt();
        entity.updatedAt = delivery.getUpdatedAt();

        return entity;
    }

    public Delivery toDomain(DeliveryEntity entity) {

        return new Delivery(
                entity.id,
                entity.customerName,
                entity.origin,
                entity.destination,
                entity.status,
                entity.createdAt,
                entity.updatedAt
        );
    }
}