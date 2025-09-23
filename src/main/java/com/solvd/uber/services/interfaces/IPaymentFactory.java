package com.solvd.uber.services.interfaces;

import com.solvd.uber.exceptions.PaymentException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;

public interface IPaymentFactory {
    IPaymentProcessor getProcessor(PaymentRequest request) throws PaymentException, ValidationException;
}
