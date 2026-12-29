package edu.fulldev.delivery.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Delivery {

    private UUID id;
    private String customerName;
    private String origin;
    private String destination;
    private DeliveryStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Delivery() {
    }

    public Delivery(String customerName,
                    String origin,
                    String destination) {

        this.id = UUID.randomUUID();
        this.customerName = customerName;
        this.origin = origin;
        this.destination = destination;
        this.status = DeliveryStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    // Construtor para reconstruir uma entrega existente
    public Delivery(UUID id,
                    String customerName,
                    String origin,
                    String destination,
                    DeliveryStatus status,
                    LocalDateTime createdAt,
                    LocalDateTime updatedAt) {

        this.id = id;
        this.customerName = customerName;
        this.origin = origin;
        this.destination = destination;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void updateStatus(DeliveryStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
}