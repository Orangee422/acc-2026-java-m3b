package org.example.model;

public class FixedAmountDiscount extends Discount{
    private final double discountAmount;

    public FixedAmountDiscount(String code, double discountAmount) {
        super(code);
        this.discountAmount = discountAmount;
    }

    @Override
    public double apply(double originalAmount) {
        return Math.max(0, originalAmount - discountAmount);
    }

    @Override
    public String toString() {
        return "Fixed discount: " + discountAmount;
    }

    // DONE
    // 'apply' formula: Math.max(0,originalAmount - amount)
}
