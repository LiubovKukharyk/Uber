
package com.solvd.uber.services;

import com.solvd.uber.enums.PaymentMethod;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentProcessor;

import java.math.BigDecimal;
import java.util.UUID;


public class CashPaymentProcessor implements IPaymentProcessor {

    @Override
    public boolean supports(PaymentRequest req) {
        return req != null && req.getMethod() == PaymentMethod.CASH;
    }

    @Override
    public PaymentResult process(PaymentRequest req) {
        
        BigDecimal amount = req.getAmount();
        return new PaymentResult(true, "CASH-" + UUID.randomUUID(), 
        		"Cash payment confirmed: " + amount);
    }
}
