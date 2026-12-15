package com.ecommerce.services;

import com.ecommerce.base.BaseService;

public class PaymentService extends BaseService {
    private boolean paymentCompleted = false;

    @Override
    public String getModuleName() {
        return "Payment Module";
    }

    public String processPayment(boolean isLoggedIn, int cartCount, double amount, String paymentMethod) {
        if (!isLoggedIn) {
            paymentCompleted = false;
            return "Payment rejected: User not logged in";
        }
        if (cartCount <= 0 || amount <= 0) {
            paymentCompleted = false;
            return "Payment rejected: No product in cart";
        }
        if (isNullOrEmpty(paymentMethod)) {
            paymentCompleted = false;
            return "Payment rejected: Invalid payment method";
        }
        paymentCompleted = true;
        return "Payment successful";
    }

    public boolean isPaymentCompleted() {
        return paymentCompleted;
    }
}
