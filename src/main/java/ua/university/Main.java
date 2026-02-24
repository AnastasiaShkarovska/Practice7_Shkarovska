package ua.university;

import task3.ReseiptService;

public class Main {
    public static void main(String[] args) {
        try {
            Order order1 = new Order(10, "usmmm@example.com", 230);
            System.out.println("Created: " + order1);

            Order order2 = new Order(-5, "notEmail", -80);
        } catch (IllegalArgumentException e) {
            System.err.println("order2 failed: " + e.getMessage());
        }

        System.out.println("\n===ReceiptService===");
        ReseiptService receiptService = new ReseiptService();
        receiptService.generate("receipt.txt", "Total: 2500 cents");
        System.out.println("Done");
    }
}
