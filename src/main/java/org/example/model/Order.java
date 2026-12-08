package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerName;
    private final List<OrderItem> items;
    private OrderStatus status;
    private Discount discount = new NoDiscount("");

    public Order(Builder builder) {
        this.customerName = builder.customerName;
        this.items = builder.items;
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item){
        // DONE: prevent adding items if order is already paid
        if(getStatus() == OrderStatus.PAID){
            System.out.println("Order is already paid!");
            return;
        }
        items.add(item);
    }

    public double calculateTotal(){
        double totalSum = 0;
        for (OrderItem item : getItems()){
            totalSum += item.calculateTotal();
        }
        if (discount.getCode().equals("NONE")){
            return totalSum;
        }
        switch(discount.getCode()){
            case "NONE":
                return totalSum;
            case "FIXED":
                return discount.apply(totalSum);
            case "PERCENTAGE":
                return discount.apply(totalSum);
            default:
                return totalSum;
        }
        // DONE: calculate total from all order items (including discounts)
    }

    public void markAsPaid(){
        // DONE: validate order is not empty
        if(items.size() > 0){
            this.status = OrderStatus.PAID;
        }
        else this.status = OrderStatus.CANCELLED;

    }

    public void applyDiscount(Discount discount){
        this.discount = discount;
    }

    public boolean isPaid(){
        return this.status == OrderStatus.PAID;
    }

    public List<OrderItem> getItems() {
        return items;
    }
    public String getCustomerName() {
        return customerName;
    }
    public OrderStatus getStatus() {
        return status;
    }

    public Discount getDiscount() {
        return discount;
    }

    public static Builder builder(){
        return new Builder();
    }
    public static class Builder{
        private String customerName;
        private List<OrderItem> items = new ArrayList<>();
        public Builder customerName(String customerName){
            this.customerName = customerName;
            return this;
        }
        public Builder addItem(OrderItem item){
            this.items.add(item);
            return this;
        }
        public Order build(){
            return new Order(this);
        }
    }
}
