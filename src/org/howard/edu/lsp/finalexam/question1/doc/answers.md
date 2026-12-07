# Question 1 - Object-Oriented Design and Refactoring

## Part C - Design Explanation and Justification

### A. Pattern Identification

The design pattern used in my refactored implementation is the Strategy Design Pattern. This pattern allows different behaviors to be defined separately and selected at runtime.

In my implementation, PaymentStrategy is the interface that defines the common processPayment() method. CreditCardPayment, PayPalPayment, and BankTransferPayment are concrete strategies that implement this interface.

PaymentProcessor acts as the context. It stores the available strategies in a HashMap and uses setPaymentType() to select the appropriate strategy. When processPayment() is called, it delegates the payment processing to the selected strategy.

This allows the same PaymentProcessor object to switch between different payment methods at runtime.

### B. Design Justification

I selected the Strategy Design Pattern because the original implementation placed all payment-processing behaviors inside a single method using if-else statements. As more payment methods are introduced, this method would become longer and harder to maintain.

In the refactored implementation, each payment method has its own class and is responsible for its own behavior. This improves encapsulation and separates responsibilities.

PaymentProcessor depends on the PaymentStrategy interface rather than directly implementing the behavior of each payment method. Through polymorphism, it can execute different payment strategies using the same processPayment() method.

The design also makes the application easier to extend and test. New payment strategies can be introduced without changing the existing payment strategy classes or the processPayment() method in PaymentProcessor.

The original payment messages and behavior for zero and negative amounts are preserved.

## Part D - Requirements Evolution

If Howard University introduces Apple Pay and Google Pay, I would make the following changes:

1. Create an ApplePayPayment class that implements the PaymentStrategy interface and provides its own implementation of processPayment(double amount).

2. Create a GooglePayPayment class that also implements PaymentStrategy and provides its own implementation of processPayment(double amount).

3. Update the PaymentProcessor constructor to register the two new strategies in the existing HashMap:

   strategies.put("APPLEPAY", new ApplePayPayment());
   strategies.put("GOOGLEPAY", new GooglePayPayment());

4. Add JUnit tests to PaymentProcessorTest to verify the new payment methods and switching between them and the existing payment methods.

The PaymentStrategy interface, existing payment strategy classes, setPaymentType() method, and processPayment() method in PaymentProcessor would not need to change.

The constructor would need to be updated because that is where the available strategies are currently registered. However, the actual payment-processing logic would remain unchanged.

This demonstrates how the Strategy Design Pattern makes the application easier to extend without rewriting existing payment behaviors.
