package com.ecommerce.services;

import com.ecommerce.base.BaseService;
import com.ecommerce.models.Product;

public class ProductService extends BaseService {
    // Encapsulated products (no HashMap, no loops)
    private final Product product1 = new Product(101, "Wireless Mouse", 25.00);
    private final Product product2 = new Product(102, "Mechanical Keyboard", 75.00);
    private final Product product3 = new Product(103, "USB-C Hub", 40.00);

    private int cartCount = 0;
    private double cartTotal = 0.0;

    @Override
    public String getModuleName() {
        return "Products Module";
    }

    public int getCatalogSize() {
        return 3;
    }

    public Product searchProductByName(String productName) {
        if (isNullOrEmpty(productName)) {
            return null;
        }
        String query = productName.trim();
        if (product1.getName().equalsIgnoreCase(query)) {
            return product1;
        } else if (product2.getName().equalsIgnoreCase(query)) {
            return product2;
        } else if (product3.getName().equalsIgnoreCase(query)) {
            return product3;
        }
        return null;
    }

    public String addToCart(int productId) {
        if (productId == product1.getId()) {
            cartCount++;
            cartTotal += product1.getPrice();
            return "Added to cart: " + product1.getName();
        } else if (productId == product2.getId()) {
            cartCount++;
            cartTotal += product2.getPrice();
            return "Added to cart: " + product2.getName();
        } else if (productId == product3.getId()) {
            cartCount++;
            cartTotal += product3.getPrice();
            return "Added to cart: " + product3.getName();
        }
        return "Product not found";
    }

    public String removeFromCart(int productId) {
        if (cartCount <= 0) {
            return "Product not in cart";
        }
        if (productId == product1.getId()) {
            cartCount--;
            cartTotal -= product1.getPrice();
            return "Removed from cart: " + product1.getName();
        } else if (productId == product2.getId()) {
            cartCount--;
            cartTotal -= product2.getPrice();
            return "Removed from cart: " + product2.getName();
        } else if (productId == product3.getId()) {
            cartCount--;
            cartTotal -= product3.getPrice();
            return "Removed from cart: " + product3.getName();
        }
        return "Product not in cart";
    }

    public double getCartTotal() {
        return cartTotal;
    }

    public int getCartCount() {
        return cartCount;
    }
}
