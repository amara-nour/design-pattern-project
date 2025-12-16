
package com.smartbooking.infrastructure.payment;

import com.smartbooking.domain.interfaces.PaymentMethod;

public class PaymentFactory {

    public static PaymentMethod create(String type) {
        return switch (type) {
            case "CARD" -> new CardPayment();
            case "PAYPAL" -> new PaypalPayment();
            default -> throw new IllegalArgumentException("Type de paiement inconnu");
        };
    }
}
