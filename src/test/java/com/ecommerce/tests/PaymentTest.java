package com.ecommerce.tests;

import com.ecommerce.models.Payment;
import com.ecommerce.services.PaymentService;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PaymentTest {
    private PaymentService paymentService;

    @BeforeMethod
    public void setUp() {
        paymentService = new PaymentService();
    }

    @Test(priority = 1)
    public void testPaymentWithoutLogin() {
        Payment payment = new Payment(false, 1, 25.00, "UPI");
        String result = paymentService.processPayment(payment);
        Assert.assertEquals(result, "Payment rejected: User not logged in");
        System.out.println("Payment Without Login Rejected");
    }

    @Test(priority = 2)
    public void testPaymentWithoutProduct() {
        Payment payment = new Payment(true, 0, 0.0, "Card");
        String result = paymentService.processPayment(payment);
        Assert.assertEquals(result, "Payment rejected: No product in cart");
        System.out.println("Payment Without Product Rejected");
    }

    @Test(priority = 3)
    public void testValidPayment() {
        Payment payment = new Payment(true, 2, 100.00, "Card");
        String result = paymentService.processPayment(payment);
        Assert.assertEquals(result, "Payment successful");
        Assert.assertTrue(paymentService.isPaymentCompleted());
        System.out.println("Payment Successful");
    }
}
