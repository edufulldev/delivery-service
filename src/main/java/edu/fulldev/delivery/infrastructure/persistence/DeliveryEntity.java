package edu.fulldev.delivery.infrastructure.persistence;

import edu.fulldev.delivery.domain.model.DeliveryStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "deliveries")
public class DeliveryEntity {

    @Id
    @Column(name = "id", nullable = false)
    public UUID id;

    @Column(name = "customer_name", nullable = false, length = 150)
    public String customerName;

    @Column(name = "origin", nullable = false, length = 255)
    public String origin;

    @Column(name = "destination", nullable = false, length = 255)
    public String destination;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    public DeliveryStatus status;

    @Column(name = "created_at", nullable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;
}
