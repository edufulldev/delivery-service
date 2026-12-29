package edu.fulldev.delivery.infrastructure.rest;

import edu.fulldev.delivery.domain.port.in.DeliveryUseCase;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@Path("/api/deliveries")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DeliveryResource {

    private final DeliveryUseCase useCase;

    @Inject
    public DeliveryResource(DeliveryUseCase useCase) {
        this.useCase = useCase;
    }

    @POST
    public Response create(@Valid @NotNull CreateDeliveryRequest request) {

        DeliveryResponse response = DeliveryResponse.fromDomain(
                useCase.create(
                        request.customerName(),
                        request.origin(),
                        request.destination()
                )
        );

        return Response.created(
                URI.create("/api/deliveries/" + response.id())
        ).entity(response).build();
    }

    @GET
    public List<DeliveryResponse> findAll() {

        return useCase.findAll()
                .stream()
                .map(DeliveryResponse::fromDomain)
                .toList();
    }

    @GET
    @Path("/{id}")
    public DeliveryResponse findById(@PathParam("id") UUID id) {

        return DeliveryResponse.fromDomain(useCase.findById(id));
    }

    @PATCH
    @Path("/{id}/status")
    public DeliveryResponse updateStatus(
            @PathParam("id") UUID id,
            @Valid @NotNull UpdateDeliveryStatusRequest request) {

        return DeliveryResponse.fromDomain(
                useCase.updateStatus(id, request.status())
        );
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") UUID id) {

        useCase.delete(id);

        return Response.noContent().build();
    }
}