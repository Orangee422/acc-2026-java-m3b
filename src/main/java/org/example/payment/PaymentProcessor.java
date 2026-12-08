package org.example.payment;

import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.model.PaymentResult;

public class PaymentProcessor {
    public PaymentResult process(Order order, PaymentMethod paymentMethod){
        // DONE: prevent paying already paid orders
        // DONE: prevent paying empty orders

        PaymentResult result;
        if (order.getStatus() == OrderStatus.NEW){
            if(!order.getItems().isEmpty()){
                System.out.println("Your items: ");
                System.out.println(order.getItems().toString());
                System.out.println(order.getDiscount().toString());
                result = paymentMethod.pay(order.calculateTotal());
            }
            else{
                result = new PaymentResult(false, "Can't pay for empty orders !");
            }

        }
        else{
            result = new PaymentResult(false, "Can't pay for an already paid order");
        }



        if(result.isSuccessful()){
            order.markAsPaid();
        }

        return result;
    }
}
