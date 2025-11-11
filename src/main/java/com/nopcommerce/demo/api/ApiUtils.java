package com.nopcommerce.demo.api;

import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;


public class ApiUtils {
    protected static final Logger logger = LogManager.getLogger(ApiUtils.class);

    public static void validateStatusCode(Response response, int expectedStatus) {
        Assert.assertEquals(response.getStatusCode(), expectedStatus,
                "Unexpected status code: " + response.getStatusCode());
        logger.info("Validated status code {} .Test passed", response.getStatusCode());
    }

    public static void validateContains(Response response, String key, String expectedValue) {
        String actual = response.jsonPath().getString(key);
        Assert.assertEquals(actual, expectedValue,
                "Expected value for key " + key + " was " + expectedValue + " but found " + actual);
        logger.info("Validated response key : '{}' ,value : '{}' .Test passed.", key, actual);
    }
}
