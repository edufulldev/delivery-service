package edu.fulldev.delivery.application.service;

import edu.fulldev.delivery.domain.event.DeliveryCreatedEvent;
import edu.fulldev.delivery.domain.model.DeliveryStatus;
import edu.fulldev.delivery.domain.port.out.ProcessedEventRepository;
import edu.fulldev.delivery.domain.port.out.DeliveryEventHistoryRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryEventServiceTest {

    @Mock
    private ProcessedEventRepository repository;

    @Mock
    private DeliveryEventHistoryRepository historyRepository;

    private DeliveryEventService service;
    private DeliveryCreatedEvent event;
    private AutoCloseable mocks;

    @BeforeEach
    void setUp() {

        mocks = MockitoAnnotations.openMocks(this);

        service = new DeliveryEventService(
                repository,
                historyRepository
        );

        event = new DeliveryCreatedEvent(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP",
                DeliveryStatus.PENDING,
                LocalDateTime.now()
        );
    }

    @AfterEach
    void tearDown() throws Exception {
        mocks.close();
    }

    @Test
    void shouldProcessNewEvent() {

        when(repository.register(
                event.eventId(),
                event.deliveryId()
        )).thenReturn(true);

        service.process(event);

        verify(repository).register(
                event.eventId(),
                event.deliveryId()
        );

        verify(historyRepository).save(event);
    }

    @Test
    void shouldIgnoreDuplicateEvent() {

        when(repository.register(
                event.eventId(),
                event.deliveryId()
        )).thenReturn(false);

        service.process(event);

        verifyNoInteractions(historyRepository);
    }

    @Test
    void shouldPropagateExceptionWhenMongoDBFails() {

        when(repository.register(
                event.eventId(),
                event.deliveryId()
        )).thenReturn(true);

        doThrow(new RuntimeException("MongoDB unavailable"))
                .when(historyRepository).save(event);

        assertThrows(
                RuntimeException.class,
                () -> service.process(event)
        );

        verify(historyRepository).save(event);
    }
}