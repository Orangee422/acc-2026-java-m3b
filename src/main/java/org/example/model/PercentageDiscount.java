package org.example.model;

public class PercentageDiscount extends Discount{
    private final double percentage;
    public PercentageDiscount(String code,double percentage){
        super(code);
        this.percentage = percentage;
    }

    public double normalizePercentage(double percentage){
        if(percentage > 100){
            return 100;
        }
        else if(percentage < 0){
            return 0;
        }
        else{
            return percentage;
        }
    }

    @Override
    public double apply(double originalAmount) {
        return originalAmount - (originalAmount * normalizePercentage(percentage) / 100);
    }

    @Override
    public String toString() {
        return "Percentage discount: " + percentage + "%";
    }
}
