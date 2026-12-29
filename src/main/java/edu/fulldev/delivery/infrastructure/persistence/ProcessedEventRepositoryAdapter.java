package edu.fulldev.delivery.infrastructure.persistence;

import edu.fulldev.delivery.domain.port.out.ProcessedEventRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;

import java.util.UUID;

@ApplicationScoped
public class ProcessedEventRepositoryAdapter implements ProcessedEventRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public boolean register(UUID eventId, UUID deliveryId) {

        int inserted = entityManager
                .unwrap(Session.class)
                .createNativeMutationQuery("""
                    INSERT INTO processed_events (
                        event_id,
                        delivery_id
                    )
                    VALUES (:eventId, :deliveryId)
                    ON CONFLICT (event_id) DO NOTHING
                    """)
                .setParameter("eventId", eventId)
                .setParameter("deliveryId", deliveryId)
                .executeUpdate();

        return inserted > 0;
    }
}
