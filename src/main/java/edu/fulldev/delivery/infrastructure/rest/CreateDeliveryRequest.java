package edu.fulldev.delivery.infrastructure.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDeliveryRequest(

        @NotBlank
        @Size(max = 150)
        String customerName,

        @NotBlank
        @Size(max = 255)
        String origin,

        @NotBlank
        @Size(max = 255)
        String destination
) {
}
