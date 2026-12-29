package edu.fulldev.delivery.infrastructure.rest.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Provider
public class DeliveryExceptionMapper implements ExceptionMapper<NoSuchElementException> {


    @Override
    public Response toResponse(NoSuchElementException exception) {

        ErrorResponse error = new ErrorResponse(
                404,
                "Not Found",
                exception.getMessage(),
                LocalDateTime.now()
        );

        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.APPLICATION_JSON)
                .entity(error)
                .build();

    }
}
