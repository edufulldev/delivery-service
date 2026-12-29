CREATE TABLE deliveries (
                            id UUID PRIMARY KEY,
                            customer_name VARCHAR(150) NOT NULL,
                            origin VARCHAR(255) NOT NULL,
                            destination VARCHAR(255) NOT NULL,
                            status VARCHAR(30) NOT NULL,
                            created_at TIMESTAMP NOT NULL,
                            updated_at TIMESTAMP NOT NULL,

                            CONSTRAINT chk_delivery_status CHECK (
                                status IN (
                                           'PENDING',
                                           'IN_TRANSIT',
                                           'DELIVERED',
                                           'CANCELLED'
                                    )
                                )
);