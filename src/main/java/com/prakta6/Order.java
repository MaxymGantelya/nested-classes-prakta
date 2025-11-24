package com.lab6;

public class Order {
    private String orderId;
    private double amount;
    private String status;

    public Order(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
        this.status = "NEW";
    }

    public String getOrderId() { return orderId; }
    public double getAmount() { return amount; }

    /**
     * 1. ВНУТРІШНІЙ КЛАС (Inner Class).
     * Використовує стан зовнішнього об'єкта (поля amount, status).
     * Не може існувати без екземпляра Order.
     */
    public class PriceCalculator {
        // Доступ до приватного поля зовнішнього класу (amount)
        public double calculateTotalWithTax() {
            double tax = 0.20; // 20% ПДВ
            return amount * (1 + tax);
        }

        public void printOrderInfo() {
            // Доступ до приватних полів orderId та status
            System.out.println("Інфо замовлення [" + orderId + "]: Статус = " + status);
        }
    }

    /**
     * 2. СТАТИЧНИЙ ВКЛАДЕНИЙ КЛАС (Static Nested Class).
     * Це просто утилітарний клас, схований всередині Order.
     * Він НЕ має доступу до this.amount чи this.orderId.
     */
    public static class Validator {
        // Утилітарний метод перевірки ID (не залежить від конкретного об'єкта)
        public static boolean isValidId(String id) {
            return id != null && id.length() > 3;
        }

        public static boolean isValidAmount(double amount) {
            return amount > 0;
        }
    }
}