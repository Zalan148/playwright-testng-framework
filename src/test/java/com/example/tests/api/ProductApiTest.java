package com.example.tests.api;

import com.example.framework.api.ProductClient;
import com.example.framework.core.BaseApiTest;
import com.example.framework.models.Product;
import com.example.framework.utils.JsonUtils;
import com.example.framework.utils.ResponseValidator;
import com.microsoft.playwright.APIResponse;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductApiTest extends BaseApiTest {
    private ProductClient productClient;
    private String createdProductId;

    @BeforeMethod(alwaysRun = true)
    public void setupClient() {
        createdProductId = null;
        productClient = new ProductClient(env, apiSecrets);
    }

    @Test
    public void createProductSuccessfully() {

        // Arrange: Prepare product data
        String productName = "API Test Product " + System.nanoTime();
        String category = "Electronics";
        double price = 99.99;

        // Act: Create product through API
        APIResponse response = productClient.createProduct(
                productName,
                category,
                price
        );

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(response, 201);

        // Deserialize response
        Product createdProduct = JsonUtils.toPojo(
                response,
                Product.class
        );

        // Save ID for cleanup
        createdProductId = createdProduct.getId();

        // Assert: Validate returned product data
        Assert.assertNotNull(
                createdProductId,
                "Created product ID should not be null"
        );

        Assert.assertEquals(
                createdProduct.getName(),
                productName
        );

        Assert.assertEquals(
                createdProduct.getCategory(),
                category
        );

        Assert.assertEquals(
                createdProduct.getPrice(),
                price,
                0.01
        );
    }

    @Test
    public void getProductByIdSuccessfully() {

        // Arrange: Create a product for this test
        String productName = "API Get Product " + System.nanoTime();
        String category = "Electronics";
        double price = 99.99;

        APIResponse createResponse = productClient.createProduct(
                productName,
                category,
                price
        );

        ResponseValidator.assertStatus(createResponse, 201);

        Product createdProduct = JsonUtils.toPojo(
                createResponse,
                Product.class
        );

        // Save ID for cleanup
        createdProductId = createdProduct.getId();

        Assert.assertNotNull(
                createdProductId,
                "Created product ID should not be null"
        );

        // Act: Retrieve the product using its ID
        APIResponse getResponse =
                productClient.getProductById(createdProductId);

        // Assert: Validate HTTP status
        ResponseValidator.assertStatus(getResponse, 200);

        // Deserialize retrieved product
        Product retrievedProduct = JsonUtils.toPojo(
                getResponse,
                Product.class
        );

        // Assert: Validate returned data
        Assert.assertEquals(
                retrievedProduct.getId(),
                createdProductId
        );

        Assert.assertEquals(
                retrievedProduct.getName(),
                productName
        );

        Assert.assertEquals(
                retrievedProduct.getCategory(),
                category
        );

        Assert.assertEquals(
                retrievedProduct.getPrice(),
                price,
                0.01
        );
    }

    @Test
    public void deleteProductSuccessfully() {

        // Arrange: Create a product
        String productName = "API Delete Product " + System.nanoTime();
        String category = "Electronics";
        double price = 99.99;

        APIResponse createResponse = productClient.createProduct(
                productName,
                category,
                price
        );

        ResponseValidator.assertStatus(createResponse, 201);

        Product createdProduct = JsonUtils.toPojo(
                createResponse,
                Product.class
        );

        createdProductId = createdProduct.getId();

        Assert.assertNotNull(
                createdProductId,
                "Created product ID should not be null"
        );

        // Act: Delete the created product
        APIResponse deleteResponse =
                productClient.deleteProduct(createdProductId);

        // Assert: Verify successful deletion
        Assert.assertTrue(
                deleteResponse.ok(),
                "Failed to delete product. HTTP status: "
                        + deleteResponse.status()
        );

        // Save deleted ID before clearing cleanup tracking
        String deletedProductId = createdProductId;

        // Prevent teardown from deleting the product again
        createdProductId = null;

        // Verify the deleted product is no longer accessible
        APIResponse getResponse =
                productClient.getProductById(deletedProductId);

        ResponseValidator.assertStatus(getResponse, 404);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanup() {
        if (productClient != null) {
            try {
                if (createdProductId != null) {
                    APIResponse deleteResponse =
                            productClient.deleteProduct(createdProductId);

                    Assert.assertTrue(
                            deleteResponse.ok(),
                            "Failed to delete test product"
                    );
                }
            } finally {
                productClient.close();
                productClient = null;
            }
        }
    }
}
