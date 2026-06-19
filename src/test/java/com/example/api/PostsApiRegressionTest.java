package com.example.api;

import com.example.api.model.PostRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

class PostsApiRegressionTest extends BaseApiTest {

    @Test
    @DisplayName("GET /posts/1 should return expected post details")
    void getPostById_shouldReturnExpectedPostDetails() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/1")
        .then()
                .spec(fastResponseSpec)
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", not(emptyOrNullString()));
    }

    @Test
    @DisplayName("POST /posts should create a post with title and body")
    void createPost_shouldReturnCreatedPostWithGivenValues() {
        PostRequest request = new PostRequest(
                "Rest Assured",
                "Test POST request body.",
                8
        );

        given()
                .spec(requestSpec)
                .body(request)
        .when()
                .post("/posts")
        .then()
                .log().all()
                .spec(fastResponseSpec)
                .statusCode(201)
                .body("title", equalTo(request.getTitle()))
                .body("body", equalTo(request.getBody()))
                .body("userId", equalTo(request.getUserId()))
                .body("id", greaterThan(0));
    }

    @Test
    @DisplayName("POST /posts should create a post with different test data")
    void createPost_withDifferentData_shouldReturnCreatedPostWithGivenValues() {
        PostRequest request = new PostRequest(
                "Regresyon testi",
                "Ayni endpoint farkli test verisiyle tekrar kontrol edilir.",
                3
        );

        given()
                .spec(requestSpec)
                .body(request)
        .when()
                .post("/posts")
        .then()
                .spec(fastResponseSpec)
                .statusCode(201)
                .body("title", equalTo(request.getTitle()))
                .body("body", equalTo(request.getBody()))
                .body("userId", equalTo(request.getUserId()))
                .body("id", greaterThan(0));
    }
}
