package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.api.ApiClient;
import com.nopcommerce.demo.api.ApiEndpoints;
import com.nopcommerce.demo.api.ApiUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ApiTest {
    @Test(description = "Verify GET /users API returns 200 and valid data")
    public void testGetUsers() {
        Response response = ApiClient.getRequest(ApiEndpoints.USERS);
        ApiUtils.validateStatusCode(response, 200);
        ApiUtils.validateContains(response, "data[0].email", "george.bluth@reqres.in");
    }

    @Test(description = "Verify POST /users API creates a new user")
    public void testCreateUser() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "QA Engineer");

        Response response = ApiClient.postRequest(ApiEndpoints.USERS, requestBody);
        ApiUtils.validateStatusCode(response, 201);
        ApiUtils.validateContains(response, "name", "John Doe");
    }
}
