package edu.fulldev.delivery.domain.event;

import edu.fulldev.delivery.domain.port.out.DeliveryCacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped
public class DeliveryCacheObserver {

    private static final Logger LOG =
            Logger.getLogger(DeliveryCacheObserver.class);

    @Inject
    DeliveryCacheRepository cacheRepository;

    public void invalidate(@Observes(during = TransactionPhase.AFTER_SUCCESS)
                           DeliveryCacheInvalidatedEvent event) {

        try {
            cacheRepository.evict(event.deliveryId());

            LOG.infof("Cache invalidated: %s", event.deliveryId());
        } catch (RuntimeException e) {
            LOG.warnf(e, "Error invalidating cache: %s",
                    event.deliveryId());
        }
    }
}
