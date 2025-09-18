package com.solvd.uber.services.interfaces;

import com.solvd.uber.models.PaymentRequest;

public interface IPaymentFactory {
    IPaymentProcessor getProcessor(PaymentRequest request);
}
