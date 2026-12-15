package com.ecommerce.services;

import com.ecommerce.base.BaseService;
import com.ecommerce.models.Payment;

public class PaymentService extends BaseService {
    private boolean paymentCompleted = false;

    @Override
    public String getModuleName() {
        return "Payment Module";
    }

    public String processPayment(Payment payment) {
        if (payment == null) {
            paymentCompleted = false;
            return "Payment rejected: Invalid payment details";
        }
        if (!payment.isLoggedIn()) {
            paymentCompleted = false;
            return "Payment rejected: User not logged in";
        }
        if (payment.getCartCount() <= 0 || payment.getAmount() <= 0) {
            paymentCompleted = false;
            return "Payment rejected: No product in cart";
        }
        if (isNullOrEmpty(payment.getPaymentMethod())) {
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
