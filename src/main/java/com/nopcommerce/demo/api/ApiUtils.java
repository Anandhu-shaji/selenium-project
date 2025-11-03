package com.nopcommerce.demo.api;

import io.restassured.response.Response;
import org.testng.Assert;


public class ApiUtils {

    public static void validateStatusCode(Response response, int expectedStatus) {
        Assert.assertEquals(response.getStatusCode(), expectedStatus,
                "❌ Unexpected status code: " + response.getStatusCode());
    }

    public static void validateContains(Response response, String key, String expectedValue) {
        String actual = response.jsonPath().getString(key);
        Assert.assertEquals(actual, expectedValue,
                "❌ Expected value for key " + key + " was " + expectedValue + " but found " + actual);
    }
}
