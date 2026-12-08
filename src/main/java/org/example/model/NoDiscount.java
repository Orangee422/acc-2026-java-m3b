package org.example.model;

public class NoDiscount extends Discount {
    private final String code = "NONE";
    public NoDiscount(String code) {
        super(code);
    }
    @Override
    public double apply(double originalAmount) {
        // DONE
        return originalAmount;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "No discount";
    }
}
