package org.example.menu;

import org.example.config.AppConfig;
import org.example.model.*;
import org.example.payment.PaymentMethod;
import org.example.payment.PaymentMethodFactory;
import org.example.payment.PaymentProcessor;

import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final PaymentProcessor paymentProcessor = new PaymentProcessor();

    private Order currentOrder;

    public void start(){
        AppConfig config = AppConfig.getInstance();
        System.out.println("Welcome to " + config.getApplicationName());

        boolean running = true;
        while(running){
            printMenu();

//            int option = Integer.parseInt(scanner.nextLine());
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option){
                case 1 -> createOrder();
                case 2 -> addItem();
                case 3 -> viewOrder();
                case 4 -> payOrder();
                case 5 -> activateDiscount();
                case 0 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void createOrder(){
        System.out.println("Customer name:");
        String customerName = scanner.nextLine();

        currentOrder = Order.builder()
                .customerName(customerName)
                .build();
        System.out.println("Order created for " + customerName);
    }

    private void addItem(){
        try {
            System.out.println("Item name:");
            String itemName = scanner.nextLine();

            System.out.println("Price:");
            double price = Double.parseDouble(scanner.nextLine());

            System.out.println("Quantity:");
            int quantity = Integer.parseInt(scanner.nextLine());

            currentOrder.addItem(new OrderItem(itemName, price, quantity));
            System.out.println("Item added to order");
        } catch(NullPointerException exception){
            System.out.println("Order doesn't exist !");
        }

    }

    private void viewOrder(){
        try{
            System.out.println("Customer: " + currentOrder.getCustomerName());
            System.out.println("Status: " +  currentOrder.getStatus());
            System.out.println("Items:");

            for (OrderItem item : currentOrder.getItems()){
                System.out.println("- " + item);
            }

            System.out.println(currentOrder.getDiscount());

            System.out.println("Total: " + currentOrder.calculateTotal());
        } catch(NullPointerException exception){
            System.out.println("Order doesn't exist !");
        }


    }

    private void payOrder(){
        try {

            System.out.println("""
                Select payment method:
                1. Credit Card
                2. PayPal
                3. Gift Card
                4. Bank Transfer
                """);
            int option = Integer.parseInt(scanner.nextLine());

            PaymentMethod paymentMethod = switch(option){
                case 1 -> createCreditCardPayment();
                case 2 -> createPaypalPayment();
                case 3 -> createGiftCardPayment();
                case 4 -> createBankPayment();
                default -> throw new IllegalArgumentException("Invalid payment method");
            };

            PaymentResult result = paymentProcessor.process(currentOrder, paymentMethod);
            System.out.println(result.getMessage());
        } catch(NullPointerException exception){
            System.out.println("Order doesn't exist !");
        }

    }

    private void activateDiscount(){
        System.out.println("Discount code:");
        String code = scanner.nextLine();

        switch(code){
            case "NONE":
                NoDiscount noDiscount = new NoDiscount(code);
                currentOrder.applyDiscount(noDiscount);
                break;
            case "FIXED":
                applyFixedAmountDiscount();
                break;
            case "PERCENTAGE":
                applyPercentageAmountDiscount();
                break;
            default:
                System.out.println("No discount found!");
                break;

        }
    }

    private void applyPercentageAmountDiscount(){
        System.out.println("Enter percentage: ");
        double percentage = Double.parseDouble(scanner.nextLine());

        PercentageDiscount percentageDiscount =
                new PercentageDiscount("PERCENTAGE", percentage);
        currentOrder.applyDiscount(percentageDiscount);
    }

    private void applyFixedAmountDiscount(){
        System.out.println("Enter discount amount:");
        double discountAmount = Double.parseDouble(scanner.nextLine());

        FixedAmountDiscount fixedDiscount = new FixedAmountDiscount("FIXED", discountAmount);
        currentOrder.applyDiscount(fixedDiscount);
    }

    private PaymentMethod createCreditCardPayment(){
        System.out.println("Card number:");
        String cardNumber =  scanner.nextLine();

        System.out.println("Card holder name:");
        String cardHolderName =  scanner.nextLine();

        if((cardHolderName.equals(currentOrder.getCustomerName()))){
            return PaymentMethodFactory.createCreditCardPayment(cardNumber,cardHolderName);
        }
        return PaymentMethodFactory.createCreditCardPayment(cardNumber, "");


    }

    private  PaymentMethod createPaypalPayment(){
        System.out.println("Email address:");
        String email = scanner.nextLine();

        return PaymentMethodFactory.createPayPalPayment(email);
    }

    private PaymentMethod createBankPayment(){
        System.out.println("Your IBAN: ");
        String IBAN = scanner.nextLine();

        return PaymentMethodFactory.createBankPayment(IBAN);
    }

    private PaymentMethod createGiftCardPayment(){
        System.out.println("Gift card code:");
        String code = scanner.nextLine();

        System.out.println("Available balance:");
        double balance = Double.parseDouble(scanner.nextLine());
        return PaymentMethodFactory.createGiftCardPayment(code, balance);
    }

    private void printMenu(){
        System.out.println("""
                1. Create order
                2. Add item to order
                3. View order
                4. Pay order
                5. Activate a discount
                0. Exit
                """);
    }
}
