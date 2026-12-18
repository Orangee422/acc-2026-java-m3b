package org.example.model;

public class NoDiscount extends Discount {

    public NoDiscount() {
        super("");
    }

    @Override
    public double apply(double originalAmount) {
        // DONE
        return originalAmount;
    }

    @Override
    public String toString() {
        return "No discount";
    }
}
