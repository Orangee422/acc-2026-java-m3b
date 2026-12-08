package org.example.model;

public class FixedAmountDiscount extends Discount{
    private static double discountAmount;

    public FixedAmountDiscount(String code, double discountAmount) {
        super("FIXED");
        setDiscountAmount(discountAmount);
    }

    public static double getDiscountAmount() {
        return discountAmount;
    }

    public static void setDiscountAmount(double discountAmount) {
        FixedAmountDiscount.discountAmount = discountAmount;
    }

    @Override
    public double apply(double originalAmount) {
        return Math.max(0, originalAmount - getDiscountAmount());
    }

    @Override
    public String toString() {
        return "Fixed discount: " + discountAmount;
    }

    // DONE
    // 'apply' formula: Math.max(0,originalAmount - amount)
}
