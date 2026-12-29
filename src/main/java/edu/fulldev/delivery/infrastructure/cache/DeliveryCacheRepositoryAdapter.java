package edu.fulldev.delivery.infrastructure.cache;

import edu.fulldev.delivery.domain.model.Delivery;
import edu.fulldev.delivery.domain.port.out.DeliveryCacheRepository;


import io.quarkus.redis.datasource.RedisDataSource;
import io.quarkus.redis.datasource.keys.KeyCommands;
import io.quarkus.redis.datasource.value.ValueCommands;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class DeliveryCacheRepositoryAdapter
        implements DeliveryCacheRepository {

    private static final String KEY_PREFIX = "delivery:";
    private static final long TTL_SECONDS = 300;

    private final ValueCommands<String, Delivery> valueCommands;
    private final KeyCommands<String> keyCommands;

    @Inject
    public DeliveryCacheRepositoryAdapter(
            RedisDataSource redisDataSource) {

        this.valueCommands =
                redisDataSource.value(Delivery.class);

        this.keyCommands =
                redisDataSource.key();
    }

    @Override
    public Optional<Delivery> findById(UUID id) {

        return Optional.ofNullable(
                valueCommands.get(buildKey(id))
        );
    }

    @Override
    public void save(Delivery delivery) {

        valueCommands.setex(
                buildKey(delivery.getId()),
                TTL_SECONDS,
                delivery
        );
    }

    @Override
    public void evict(UUID id) {

        keyCommands.del(buildKey(id));
    }

    private String buildKey(UUID id) {
        return KEY_PREFIX + id;
    }
}