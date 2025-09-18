
package com.solvd.uber.services;

import com.solvd.uber.enums.PaymentMethod;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentProcessor;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class CardPaymentProcessor implements IPaymentProcessor {

    @Override
    public boolean supports(PaymentRequest req) {
        return req != null && req.getMethod() == PaymentMethod.CARD;
    }

    @Override
    public PaymentResult process(PaymentRequest req) {
        validate(req);

        BigDecimal amount = req.getAmount();
        String network = req.getCardNetwork().name();

        return new PaymentResult(true, network + "-" + UUID.randomUUID(), "Paid: " + amount);
       
    }

    private void validate(PaymentRequest req) {
        Objects.requireNonNull(req.getAmount(), "amount is required");
        Objects.requireNonNull(req.getCardNetwork(), "cardNetwork is required for CARD");
        if (isBlank(req.getMaskedPan())) throw new IllegalArgumentException("maskedPan is required");
        if (isBlank(req.getExpiry())) throw new IllegalArgumentException("expiry is required");
        if (isBlank(req.getCvv())) throw new IllegalArgumentException("cvv is required");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
