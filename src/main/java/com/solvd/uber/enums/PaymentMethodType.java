package com.solvd.uber.enums;

public enum PaymentMethodType {
    CASH,
    CARD,
    WALLET;

    public static PaymentMethodType from(PaymentMethod method) {
        if (method == null) return null;
        return switch (method) {
            case CASH -> CASH;
            case CARD -> CARD;
            case APPLEPAY, GOOGLEPAY -> WALLET;
        };
    }
}