package com.nopcommerce.demo.tests;

import com.aventstack.extentreports.ExtentTest;
import com.nopcommerce.demo.api.ApiClient;
import com.nopcommerce.demo.api.ApiEndpoints;
import com.nopcommerce.demo.api.ApiUtils;
import com.nopcommerce.demo.base.APIBaseTest;
import com.nopcommerce.demo.reporting.TestListener;
import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;
@Listeners(TestListener.class)
public class ApiTest extends APIBaseTest {
    @Test(description = "Verify GET /users API returns 200 and valid data")
    public void testGetUsers() {
        ExtentTest test=extent.createTest("Get User API test").assignCategory("API Test");
        Response response = ApiClient.getRequest(ApiEndpoints.USERS);
        ApiUtils.validateStatusCode(response, 200);
        ApiUtils.validateContains(response, "data.email", "janet.weaver@reqres.in");
    }

    @Test(description = "Verify POST /users API creates a new user")
    public void testCreateUser() {
        ExtentTest test=extent.createTest("Create User API test using POST").assignCategory("API Test");
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "QA Engineer");

        Response response = ApiClient.postRequest(ApiEndpoints.USERS, requestBody);
        ApiUtils.validateStatusCode(response, 201);
        ApiUtils.validateContains(response, "name", "John Doe");
    }
}
