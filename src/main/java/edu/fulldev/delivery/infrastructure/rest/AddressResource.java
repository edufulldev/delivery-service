package edu.fulldev.delivery.infrastructure.rest;

import edu.fulldev.delivery.infrastructure.client.viacep.ViaCepResponse;
import edu.fulldev.delivery.infrastructure.client.viacep.ViaCepService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api/addresses")
@Produces(MediaType.APPLICATION_JSON)
public class AddressResource {

    @Inject
    ViaCepService viaCepService;

    @GET
    @Path("/{cep}")
    public ViaCepResponse findByCep(@PathParam("cep") String cep) {

        cep = cep.replace("-", "");

        if (!cep.matches("\\d{8}")) {
            throw new BadRequestException("Invalid CEP");
        }

        ViaCepResponse response = viaCepService.findByCep(cep);

        if (Boolean.TRUE.equals(response.erro())) {
            throw new NotFoundException("CEP not found");
        }

        return response;
    }
}
