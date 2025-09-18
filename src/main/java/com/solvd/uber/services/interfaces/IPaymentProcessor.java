package com.solvd.uber.services.interfaces;

import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;


public interface IPaymentProcessor {
    boolean supports(PaymentRequest req);
    PaymentResult process(PaymentRequest req);
}
