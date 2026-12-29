package edu.fulldev.delivery.infrastructure.client.viacep;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.InjectMock;

import jakarta.inject.Inject;
import jakarta.ws.rs.ServiceUnavailableException;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@QuarkusTest
class ViaCepServiceTest {

    @InjectMock
    @RestClient
    ViaCepClient client;

    @Inject
    ViaCepService service;

    @Test
    void shouldFindAddressSuccessfully() {

        ViaCepResponse response = new ViaCepResponse(
                "12210-000",
                "Rua Vilaça",
                "",
                "Centro",
                "São José dos Campos",
                "SP",
                null
        );

        when(client.findByCep("12210000"))
                .thenReturn(response);

        ViaCepResponse result = service.findByCep("12210000");

        assertNotNull(result);
        assertEquals("São José dos Campos", result.localidade());

        verify(client).findByCep("12210000");
    }

    @Test
    void shouldRetryAfterTemporaryFailure() {

        ViaCepResponse response = new ViaCepResponse(
                "12210-000",
                "Rua Vilaça",
                "",
                "Centro",
                "São José dos Campos",
                "SP",
                null
        );

        when(client.findByCep("12210000"))
                .thenThrow(new RuntimeException("Temporary failure"))
                .thenReturn(response);

        ViaCepResponse result = service.findByCep("12210000");

        assertNotNull(result);

        verify(client, times(2)).findByCep("12210000");
    }

    @Test
    void shouldExecuteFallbackWhenServiceIsUnavailable() {

        when(client.findByCep("12210000"))
                .thenThrow(new RuntimeException("ViaCEP unavailable"));

        assertThrows(
                ServiceUnavailableException.class,
                () -> service.findByCep("12210000")
        );
    }
}