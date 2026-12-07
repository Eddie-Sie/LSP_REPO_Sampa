package org.howard.edu.lsp.finalexam.question1;

/**
 * Implements the bank transfer payment strategy.
 */
public class BankTransferPayment implements PaymentStrategy {

    /**
     * Processes a bank transfer payment.
     *
     * @param amount the payment amount
     * @return the bank transfer payment message
     */
    @Override
    public String processPayment(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}
