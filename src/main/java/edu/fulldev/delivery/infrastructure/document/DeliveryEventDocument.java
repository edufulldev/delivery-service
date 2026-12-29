package edu.fulldev.delivery.infrastructure.document;

import io.quarkus.mongodb.panache.common.MongoEntity;
import org.bson.codecs.pojo.annotations.BsonId;

import java.time.LocalDateTime;

@MongoEntity(collection = "delivery_events")
public class DeliveryEventDocument {

    @BsonId
    public String eventId;

    public String deliveryId;
    public String eventType;
    public String customerName;
    public String origin;
    public String destination;
    public String status;

    public LocalDateTime occurredAt;
    public LocalDateTime processedAt;
}
