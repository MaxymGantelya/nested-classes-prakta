package com.lab6;

// Інтерфейс, який ми реалізуємо анонімно
public interface IPaymentListener {
    void onPaymentSuccess(String orderId, double amount);
}