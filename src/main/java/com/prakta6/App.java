package com.lab6;

public class App {
    public static void main(String[] args) {
        System.out.println("--- 1. Static Nested Class (Валідація без створення об'єкта) ---");
        
        String testId = "ORD-123";
        // Викликаємо статичний метод вкладеного класу напряму
        boolean isValid = Order.Validator.isValidId(testId);
        System.out.println("Чи валідний ID '" + testId + "': " + isValid);


        System.out.println("\n--- 2. Inner Class (Робота зі станом об'єкта) ---");
        
        // Створюємо зовнішній об'єкт
        Order myOrder = new Order(testId, 100.0);
        
        // Створюємо об'єкт внутрішнього класу (потрібен екземпляр myOrder)
        Order.PriceCalculator calculator = myOrder.new PriceCalculator();
        
        calculator.printOrderInfo();
        System.out.println("Сума з податком: " + calculator.calculateTotalWithTax());


        System.out.println("\n--- 3. Anonymous Class (Обробка події) ---");

        // Створюємо анонімний клас, реалізуючи інтерфейс IPaymentListener
        IPaymentListener processor = new IPaymentListener() {
            @Override
            public void onPaymentSuccess(String orderId, double amount) {
                System.out.println("LOG: Оплата пройшла успішно!");
                System.out.println("LOG: Замовлення: " + orderId + ", Сума списання: " + amount);
            }
        };

        // Викликаємо метод анонімного класу
        processor.onPaymentSuccess(myOrder.getOrderId(), 120.0);
    }
}