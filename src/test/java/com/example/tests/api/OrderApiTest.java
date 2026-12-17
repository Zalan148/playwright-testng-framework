package com.example.tests.api;

import com.example.framework.api.OrderClient;
import com.example.framework.core.BaseApiTest;
import com.example.framework.models.Order;
import com.example.framework.utils.JsonUtils;
import com.example.framework.utils.ResponseValidator;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrderApiTest extends BaseApiTest {
    private OrderClient orderClient;
    private String createdOrderId;

    @BeforeMethod(alwaysRun = true)
    public void setupClient() {
        createdOrderId = null;
        orderClient = new OrderClient(env, apiSecrets);
    }

    @Test
    public void createOrderSuccessfully() {

        // Arrange: Prepare order data
        String userId = "USER-001";
        String productId = "PROD-ABC";
        int quantity = 2;

        // Act: Create order through API
        APIResponse response = orderClient.createOrder(
                userId,
                productId,
                quantity
        );

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(response, 201);

        // Deserialize response
        Order createdOrder = JsonUtils.toPojo(
                response,
                Order.class
        );

        // Save ID for cleanup
        createdOrderId = createdOrder.getId();

        System.out.println("Created Order ID: " + createdOrderId);

        APIResponse getResponse =
                orderClient.getOrderById(createdOrderId);

        System.out.println("GET Order Status: " + getResponse.status());
        System.out.println("GET Order Response: " + getResponse.text());

        // Assert: Validate returned order data
        Assert.assertNotNull(
                createdOrderId,
                "Created order ID should not be null"
        );

        Assert.assertEquals(
                createdOrder.getUserId(),
                userId
        );

        Assert.assertEquals(
                createdOrder.getProductId(),
                productId
        );

        Assert.assertEquals(
                createdOrder.getQuantity(),
                quantity
        );
    }

    @Test
    public void getOrderByIdSuccessfully() {

        // Arrange: Create an order for this test
        String userId = "USER-001";
        String productId = "PROD-ABC";
        int quantity = 2;

        APIResponse createResponse = orderClient.createOrder(
                userId,
                productId,
                quantity
        );

        ResponseValidator.assertStatus(createResponse, 201);

        Order createdOrder = JsonUtils.toPojo(
                createResponse,
                Order.class
        );

        // Save ID for cleanup
        createdOrderId = createdOrder.getId();

        Assert.assertNotNull(
                createdOrderId,
                "Created order ID should not be null"
        );

        // Act: Retrieve the order using its ID
        APIResponse getResponse =
                orderClient.getOrderById(createdOrderId);

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(getResponse, 200);

        // Deserialize retrieved order
        Order retrievedOrder = JsonUtils.toPojo(
                getResponse,
                Order.class
        );

        // Assert: Validate returned data
        Assert.assertEquals(
                retrievedOrder.getId(),
                createdOrderId
        );

        Assert.assertEquals(
                retrievedOrder.getUserId(),
                userId
        );

        Assert.assertEquals(
                retrievedOrder.getProductId(),
                productId
        );

        Assert.assertEquals(
                retrievedOrder.getQuantity(),
                quantity
        );
    }

    @Test
    public void deleteOrderSuccessfully() {

        // Arrange: Create an order
        String userId = "USER-001";
        String productId = "PROD-ABC";
        int quantity = 2;

        APIResponse createResponse = orderClient.createOrder(
                userId,
                productId,
                quantity
        );

        ResponseValidator.assertStatus(createResponse, 201);

        Order createdOrder = JsonUtils.toPojo(
                createResponse,
                Order.class
        );

        createdOrderId = createdOrder.getId();

        Assert.assertNotNull(
                createdOrderId,
                "Created order ID should not be null"
        );

        // Act: Delete the created order
        APIResponse deleteResponse =
                orderClient.deleteOrder(createdOrderId);

        // Assert: Verify successful deletion
        Assert.assertTrue(
                deleteResponse.ok(),
                "Failed to delete order. HTTP status: "
                        + deleteResponse.status()
        );

        // Save deleted ID before clearing cleanup tracking
        String deletedOrderId = createdOrderId;

        // Prevent teardown from deleting the order again
        createdOrderId = null;

        // Verify the deleted order is no longer accessible
        APIResponse getResponse =
                orderClient.getOrderById(deletedOrderId);

        ResponseValidator.assertStatus(getResponse, 404);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (orderClient != null) {
            try {
                if (createdOrderId != null) {
                    APIResponse deleteResponse =
                            orderClient.deleteOrder(createdOrderId);

                    Assert.assertTrue(
                            deleteResponse.ok(),
                            "Failed to delete test order. HTTP status: "
                                    + deleteResponse.status()
                    );
                }
            } finally {
                orderClient.close();
                orderClient = null;
            }
        }
    }
}
