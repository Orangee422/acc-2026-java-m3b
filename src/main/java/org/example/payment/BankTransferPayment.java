package org.example.payment;

import org.example.model.PaymentResult;

public class BankTransferPayment extends PaymentMethod{
    private final String iban;
    protected BankTransferPayment(String iban) {
        super("Bank Transfer");
        this.iban = iban;
    }

    @Override
    protected PaymentResult processPayment(double amount) {
        if(iban.length() <= 4 || iban.length() >= 34){
            return new PaymentResult(false, "Invalid IBAN");
        }
        return new PaymentResult(true, "Paid " + amount + " with a transfer from your bank account");
    }
}
