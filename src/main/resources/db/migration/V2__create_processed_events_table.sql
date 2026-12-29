CREATE TABLE processed_events (
                                  event_id UUID PRIMARY KEY,
                                  delivery_id UUID NOT NULL,
                                  processed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);