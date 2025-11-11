package com.nopcommerce.demo.tests;

import com.aventstack.extentreports.ExtentTest;
import com.nopcommerce.demo.api.ApiClient;
import com.nopcommerce.demo.api.ApiEndpoints;
import com.nopcommerce.demo.api.ApiUtils;
import com.nopcommerce.demo.reporting.TestListener;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static com.nopcommerce.demo.reporting.ExtentManager.extent;

@Listeners(TestListener.class)
public class ApiTest {
    private static final Logger logger = LogManager.getLogger(ApiTest.class);

    @Test(description = "Verify GET /users API returns 200 and valid data")
    public void testGetUsers() {
        ExtentTest test = extent.createTest("Get User API test").assignCategory("API Test");
        logger.info("Starting test: Verify GET /users API returns 200 and valid data");
        logger.debug("Sending GET request to endpoint: {}", ApiEndpoints.USERS);
        Response response = ApiClient.getRequest(ApiEndpoints.USERS);
        logger.info("Response received with status code: {}", response.getStatusCode());
        ApiUtils.validateStatusCode(response, 200);
        logger.info("Status code validation passed..");
        ApiUtils.validateContains(response, "data.email", "janet.weaver@reqres.in");
        logger.info("Email validation successful.");
    }

    @Test(description = "Verify POST /users API creates a new user")
    public void testCreateUser() {
        ExtentTest test = extent.createTest("Create User API test using POST").assignCategory("API Test");
        logger.info("Starting test: Verify POST /users API creates a new user");
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "QA Engineer");
        logger.debug("Request body: {}", requestBody);
        logger.debug("Sending POST request to endpoint: {}", ApiEndpoints.USERS);

        Response response = ApiClient.postRequest(ApiEndpoints.USERS, requestBody);
        logger.info("Response received with status code: {}", response.getStatusCode());
        ApiUtils.validateStatusCode(response, 201);
        logger.info("Status code validation passed.");
        logger.debug("Validating response contains expected name field...");
        ApiUtils.validateContains(response, "name", "John Doe");
        logger.info("User creation validated successfully.");

    }
}
