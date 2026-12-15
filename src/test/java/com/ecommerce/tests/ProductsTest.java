package com.ecommerce.tests;

import com.ecommerce.models.Product;
import com.ecommerce.services.ProductService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductsTest {
    private ProductService productService;

    @BeforeMethod
    public void setUp() {
        productService = new ProductService();
    }

    @Test(priority = 1)
    public void testProductsDisplayed() {
        Assert.assertTrue(productService.getCatalogSize() > 0);
        System.out.println("Products Displayed Successfully");
    }

    @Test(priority = 2)
    public void testSearchExistingProduct() {
        Product found = productService.searchProductByName("Wireless Mouse");
        Assert.assertNotNull(found);
        Assert.assertEquals(found.getId(), 101);
        System.out.println("Product Search Passed");
    }

    @Test(priority = 3)
    public void testSelectProductAndCartTotal() {
        Assert.assertEquals(productService.addToCart(101), "Added to cart: Wireless Mouse");
        Assert.assertEquals(productService.addToCart(102), "Added to cart: Mechanical Keyboard");
        Assert.assertEquals(productService.getCartCount(), 2);
        Assert.assertEquals(productService.getCartTotal(), 100.00);
        System.out.println("Product Selected Successfully");
    }

    @Test(priority = 4)
    public void testSearchNonExistingProduct() {
        Product found = productService.searchProductByName("Gaming Chair");
        Assert.assertNull(found);
        System.out.println("Unavailable Product Validation Passed");
    }
}
