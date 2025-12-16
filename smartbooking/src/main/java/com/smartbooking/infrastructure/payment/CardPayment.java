package com.smartbooking.infrastructure.payment;

import com.smartbooking.domain.interfaces.PaymentMethod;

public class CardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Paiement par carte : " + amount);
    }
}
