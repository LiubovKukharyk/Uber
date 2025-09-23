package com.solvd.uber.services.interfaces;

import com.solvd.uber.exceptions.PaymentException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;

public interface IPaymentProcessor {
    boolean supports(PaymentRequest req) throws ValidationException;
    PaymentResult process(PaymentRequest req) throws PaymentException, ValidationException;
}