package com.nopcommerce.demo.api;

import io.restassured.response.Response;

import io.restassured.RestAssured;

import java.util.Map;

public class ApiClient {


        public static Response getRequest(String endpoint) {
            return RestAssured
                    .given()
                    .log().all()
                    .when()
                    .get(endpoint)
                    .then()
                    .log().all()
                    .extract().response();
        }

        public static Response getRequest(String endpoint, Map<String, ?> pathParams) {
            return RestAssured
                    .given()
                    .log().all()
                    .pathParams(pathParams)
                    .when()
                    .get(endpoint)
                    .then()
                    .log().all()
                    .extract()
                    .response();
        }

        public static Response postRequest(String endpoint, Object body) {
            return  RestAssured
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

