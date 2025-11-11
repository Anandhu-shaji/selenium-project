package com.nopcommerce.demo.api;

import io.restassured.response.Response;
import io.restassured.RestAssured;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ApiClient {
    protected static final Logger logger = LogManager.getLogger(ApiClient.class);

    public static Response getRequest(String endpoint) {
        logger.info("Calling GET request with endpoint {}", endpoint);
        return RestAssured
                .given()
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response postRequest(String endpoint, Object body) {
        logger.info("Calling POST request with endpoint {}", endpoint);
        return RestAssured
                .given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
}

