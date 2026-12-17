package com.example.tests.api;

import com.example.framework.api.UserClient;
import com.example.framework.core.BaseApiTest;
import com.example.framework.models.User;
import com.example.framework.utils.JsonUtils;
import com.example.framework.utils.ResponseValidator;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserApiTest extends BaseApiTest {
    private UserClient userClient;
    private String createdUserId;

    @BeforeMethod(alwaysRun = true)
    public void setupClient() {
        createdUserId = null;
        userClient = new UserClient(env, apiSecrets);
    }

    @Test
    public void createUserSuccessfully() {

        // Arrange: Prepare test data
        String username = "api_test_" + System.nanoTime();
        String email = username + "@example.com";

        // Act: Create user through API
        APIResponse response = userClient.createUser(
                username,
                email
        );

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(response, 201);

        // Deserialize response
        User createdUser = JsonUtils.toPojo(response, User.class);

        // Save ID for cleanup
        createdUserId = createdUser.getId();

        // Assert: Validate response data
        Assert.assertNotNull(createdUserId);
        Assert.assertEquals(createdUser.getUsername(), username);
        Assert.assertEquals(createdUser.getEmail(), email);
    }

    @Test
    public void getUserByIdSuccessfully() {

        // Arrange: Create a user for this test
        String username = "api_get_user_" + System.nanoTime();
        String email = username + "@example.com";

        APIResponse createResponse = userClient.createUser(
                username,
                email
        );

        ResponseValidator.assertStatus(createResponse, 201);

        User createdUser = JsonUtils.toPojo(
                createResponse,
                User.class
        );

        // Save ID for cleanup
        createdUserId = createdUser.getId();

        Assert.assertNotNull(
                createdUserId,
                "Created user ID should not be null"
        );

        // Act: Retrieve the user using its ID
        APIResponse getResponse =
                userClient.getUserById(createdUserId);

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(getResponse, 200);

        // Deserialize retrieved user
        User retrievedUser = JsonUtils.toPojo(
                getResponse,
                User.class
        );

        // Assert: Validate returned data
        Assert.assertEquals(
                retrievedUser.getId(),
                createdUserId
        );

        Assert.assertEquals(
                retrievedUser.getUsername(),
                username
        );

        Assert.assertEquals(
                retrievedUser.getEmail(),
                email
        );
    }

    @Test
    public void deleteUserSuccessfully() {

        // Arrange: Create a user
        String username = "api_delete_user_" + System.nanoTime();
        String email = username + "@example.com";

        APIResponse createResponse = userClient.createUser(
                username,
                email
        );

        ResponseValidator.assertStatus(createResponse, 201);

        User createdUser = JsonUtils.toPojo(
                createResponse,
                User.class
        );

        createdUserId = createdUser.getId();

        Assert.assertNotNull(
                createdUserId,
                "Created user ID should not be null"
        );

        // Act: Delete the created user
        APIResponse deleteResponse =
                userClient.deleteUser(createdUserId);

        // Assert: Verify successful deletion
        Assert.assertTrue(
                deleteResponse.ok(),
                "Failed to delete user. HTTP status: "
                        + deleteResponse.status()
        );

        // Save the deleted ID before clearing cleanup tracking
        String deletedUserId = createdUserId;

        // User has been deleted, so teardown should not delete it again
        createdUserId = null;

        // Verify the deleted user is no longer accessible
        APIResponse getResponse =
                userClient.getUserById(deletedUserId);

        ResponseValidator.assertStatus(getResponse, 404);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (userClient != null) {
            try {
                // Remove test data
                if (createdUserId != null) {
                    APIResponse deleteResponse =
                            userClient.deleteUser(createdUserId);

                    Assert.assertTrue(
                            deleteResponse.ok(),
                            "Failed to delete test user"
                    );
                }
            } finally {
                // Release API resources
                userClient.close();
                userClient = null;
            }
        }
    }
}
