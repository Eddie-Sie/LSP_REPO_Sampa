package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Processes payments using interchangeable payment strategies.
 * The selected payment method can be changed at runtime.
 */
public class PaymentProcessor {

    private final Map<String, PaymentStrategy> strategies;
    private PaymentStrategy currentStrategy;

    /**
     * Creates a payment processor with the supported payment strategies.
     * No payment strategy is selected initially.
     */
    public PaymentProcessor() {
        strategies = new HashMap<>();
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment strategy using a case-insensitive name.
     *
     * @param paymentType the requested payment type
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        PaymentStrategy strategy =
                strategies.get(paymentType.toUpperCase(Locale.ROOT));

        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        currentStrategy = strategy;
    }

    /**
     * Processes a payment using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the payment message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("No payment type selected");
        }

        return currentStrategy.processPayment(amount);
    }
}
