package edu.fulldev.delivery.infrastructure.rest;

import edu.fulldev.delivery.domain.model.DeliveryStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateDeliveryStatusRequest(

        @NotNull
        DeliveryStatus status
) {
}
