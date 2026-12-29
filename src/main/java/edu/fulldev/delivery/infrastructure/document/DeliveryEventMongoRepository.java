package edu.fulldev.delivery.infrastructure.document;

import io.quarkus.mongodb.panache.PanacheMongoRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DeliveryEventMongoRepository implements PanacheMongoRepositoryBase<DeliveryEventDocument, String> {
}
