package org.example.payment;

import org.example.model.PaymentResult;

public class CreditCardPayment extends PaymentMethod {
    private final String cardNumber;
    private final String cardHolderName;

    public CreditCardPayment(String cardNumber, String cardHolderName) {
        super("CreditCard");
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public PaymentResult processPayment(double amount) {
        // DONE: add basic validations
        if(cardHolderName.equals("")){
            return new PaymentResult(false, "Can't pay with an empty name field!");
        }
        else if(cardNumber.length() >= 12){
            return new PaymentResult(true, "Paid " + amount + " using credit card ending with " + cardNumber.substring(cardNumber.length() - 4));
        }
        else{
            return new PaymentResult(false, "Invalid card number!");
        }

    }
}
