package edu.fulldev.delivery.infrastructure.rest;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class DeliveryResourceTest {

    @Test
    void shouldFindAllDeliveries() {

        given()
                .when()
                .get("/api/deliveries")
                .then()
                .statusCode(200)
                .body("$", instanceOf(java.util.List.class));
    }

    @Test
    void shouldReturnNotFoundWhenDeliveryDoesNotExist() {

        given()
                .pathParam("id", UUID.randomUUID().toString())
                .when()
                .get("/api/deliveries/{id}")
                .then()
                .statusCode(404);
    }

    @Test
    void shouldRejectInvalidDelivery() {

        given()
                .contentType("application/json")
                .body("""
                        {
                            "customerName": "",
                            "origin": "",
                            "destination": ""
                        }
                        """)
                .when()
                .post("/api/deliveries")
                .then()
                .statusCode(400);
    }

    @Test
    void shouldRejectInvalidCep() {

        given()
                .when()
                .get("/api/addresses/123")
                .then()
                .statusCode(400);
    }
}