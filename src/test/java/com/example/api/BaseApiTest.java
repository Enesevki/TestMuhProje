package com.example.api;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.BeforeAll;

import static org.hamcrest.Matchers.lessThan;

abstract class BaseApiTest {

    protected static final long MAX_RESPONSE_TIME_MS = 1000L;
    protected static RequestSpecification requestSpec;
    protected static ResponseSpecification fastResponseSpec;
    @BeforeAll
    static void setUpApiClient() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.METHOD)
                .log(LogDetail.URI)
                .build();

        fastResponseSpec = new ResponseSpecBuilder()
                .expectResponseTime(lessThan(MAX_RESPONSE_TIME_MS))
                .build();
    }
}
