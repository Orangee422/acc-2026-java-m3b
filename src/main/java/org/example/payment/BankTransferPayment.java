package org.example.payment;

import org.example.model.PaymentResult;

public class BankTransferPayment extends PaymentMethod{
    private final String IBAN;
    protected BankTransferPayment(String IBAN) {
        super("Bank Transfer");
        this.IBAN = IBAN;
    }

    @Override
    protected PaymentResult processPayment(double amount) {
        if(IBAN.length() <= 4 || IBAN.length() >= 34){
            return new PaymentResult(false, "Invalid IBAN");
        }
        return new PaymentResult(true, "Paid " + amount + " with a transfer from your bank account");
    }
}
