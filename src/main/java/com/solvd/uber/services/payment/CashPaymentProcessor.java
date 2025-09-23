
package com.solvd.uber.services.payment;

import com.solvd.uber.enums.PaymentMethod;
import com.solvd.uber.exceptions.PaymentException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentProcessor;

import java.math.BigDecimal;
import java.util.UUID;

public class CashPaymentProcessor implements IPaymentProcessor {

    @Override
    public boolean supports(PaymentRequest req) throws ValidationException {
        if (req == null) throw new ValidationException("PaymentRequest is null");
        return req.getMethod() == PaymentMethod.CASH;
    }

    @Override
    public PaymentResult process(PaymentRequest req) throws PaymentException, ValidationException {
        if (req == null) throw new ValidationException("PaymentRequest is null");
        BigDecimal amount = req.getAmount();
        if (amount == null || amount.signum() <= 0)
            throw new ValidationException("Invalid amount");
        return new PaymentResult(true, "CASH-" + UUID.randomUUID(), "Cash payment accepted: " + amount);
    }
}
