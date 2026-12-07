package org.howard.edu.lsp.finalexam.question1;

/**
 * Defines the common behavior for all payment strategies.
 */
public interface PaymentStrategy {

    /**
     * Processes a payment using the implemented payment method.
     *
     * @param amount the payment amount
     * @return the payment message
     */
    String processPayment(double amount);
}
