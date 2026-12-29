package edu.fulldev.delivery.application.service;

import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.port.out.DeliveryRepository;
import edu.fulldev.delivery.domain.port.out.DeliveryCacheRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    @Mock
    private DeliveryRepository repository;

    @Mock
    private DeliveryCacheRepository cacheRepository;

    private DeliveryService service;
    private Delivery delivery;
    private AutoCloseable mocks;

    @BeforeEach
    void setUp() throws Exception {

        mocks = MockitoAnnotations.openMocks(this);

        service = new DeliveryService(repository);

        injectField("cacheRepository", cacheRepository);

        delivery = new Delivery(
                "Eduardo Cesar",
                "São José dos Campos - SP",
                "São Paulo - SP"
        );
    }

    @AfterEach
    void tearDown() throws Exception {
        mocks.close();
    }

    private void injectField(String fieldName, Object value)
            throws Exception {

        Field field = DeliveryService.class
                .getDeclaredField(fieldName);

        field.setAccessible(true);
        field.set(service, value);
    }

    @Test
    void shouldFindAllDeliveries() {

        when(repository.findAll())
                .thenReturn(List.of(delivery));

        List<Delivery> result = service.findAll();

        assertEquals(1, result.size());
        assertEquals(
                delivery.getId(),
                result.getFirst().getId()
        );

        verify(repository).findAll();
    }

    @Test
    void shouldFindDeliveryFromCache() {

        when(cacheRepository.findById(delivery.getId()))
                .thenReturn(Optional.of(delivery));

        Delivery result = service.findById(delivery.getId());

        assertNotNull(result);
        assertEquals(delivery.getId(), result.getId());

        verify(cacheRepository).findById(delivery.getId());
        verify(repository, never()).findById(any());
    }

    @Test
    void shouldFindDeliveryFromDatabaseWhenCacheMiss() {

        when(cacheRepository.findById(delivery.getId()))
                .thenReturn(Optional.empty());

        when(repository.findById(delivery.getId()))
                .thenReturn(Optional.of(delivery));

        Delivery result = service.findById(delivery.getId());

        assertNotNull(result);
        assertEquals(delivery.getId(), result.getId());

        verify(cacheRepository).findById(delivery.getId());
        verify(repository).findById(delivery.getId());
        verify(cacheRepository).save(delivery);
    }

    @Test
    void shouldFindDeliveryWhenRedisIsUnavailable() {

        when(cacheRepository.findById(delivery.getId()))
                .thenThrow(new RuntimeException("Redis unavailable"));

        when(repository.findById(delivery.getId()))
                .thenReturn(Optional.of(delivery));

        Delivery result = service.findById(delivery.getId());

        assertNotNull(result);
        assertEquals(delivery.getId(), result.getId());

        verify(cacheRepository).findById(delivery.getId());
        verify(repository).findById(delivery.getId());
    }

    @Test
    void shouldThrowExceptionWhenDeliveryNotFound() {

        UUID id = UUID.randomUUID();

        when(cacheRepository.findById(id))
                .thenReturn(Optional.empty());

        when(repository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                NoSuchElementException.class,
                () -> service.findById(id)
        );

        verify(repository).findById(id);
        verify(cacheRepository, never()).save(any());
    }
}