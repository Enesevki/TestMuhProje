package com.example.api;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class UsersApiRegressionTest extends BaseApiTest {

    @Test
    @DisplayName("GET /users/1 should return expected user details")
    void getUserById_shouldReturnExpectedUserDetails() {
        given()
                .spec(requestSpec)
        .when()
                .get("/users/1")
        .then()
                .spec(fastResponseSpec)
                .statusCode(200)
                .body("id", equalTo(1))
                .body("username", equalTo("Bret"))
                .body("address.city", equalTo("Gwenborough"));
    }
}
