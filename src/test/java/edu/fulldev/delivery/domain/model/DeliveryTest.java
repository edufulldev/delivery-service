package edu.fulldev.delivery.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryTest {

    @Test
    void shouldCreateDeliveryWithPendingStatus() {

        Delivery delivery = new Delivery(
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP"
        );

        assertNotNull(delivery.getId());
        assertEquals("Eduardo Cesar", delivery.getCustomerName());
        assertEquals("São José dos Campos - SP", delivery.getOrigin());
        assertEquals("São Paulo - SP", delivery.getDestination());
        assertEquals(DeliveryStatus.PENDING, delivery.getStatus());
        assertNotNull(delivery.getCreatedAt());
        assertNotNull(delivery.getUpdatedAt());
    }

    @Test
    void shouldUpdateDeliveryStatusToInTransit() {

        Delivery delivery = new Delivery(
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP"
        );

        delivery.updateStatus(DeliveryStatus.IN_TRANSIT);

        assertEquals(DeliveryStatus.IN_TRANSIT, delivery.getStatus());
    }

    @Test
    void shouldUpdateDeliveryStatusToDelivered() {

        Delivery delivery = new Delivery(
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP"
        );

        delivery.updateStatus(DeliveryStatus.IN_TRANSIT);
        delivery.updateStatus(DeliveryStatus.DELIVERED);

        assertEquals(DeliveryStatus.DELIVERED, delivery.getStatus());
    }

    @Test
    void shouldCancelDelivery() {

        Delivery delivery = new Delivery(
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP"
        );

        delivery.updateStatus(DeliveryStatus.CANCELLED);

        assertEquals(DeliveryStatus.CANCELLED, delivery.getStatus());
    }
}