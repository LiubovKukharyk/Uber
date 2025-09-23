package com.solvd.uber.services;

import com.solvd.uber.exceptions.PaymentException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentFactory;
import com.solvd.uber.services.interfaces.IPaymentProcessor;
import com.solvd.uber.services.payment.PaymentFactory;

import java.util.Objects;

public final class PaymentService {
    private final IPaymentFactory factory;

    private PaymentService(IPaymentFactory factory) {
        this.factory = Objects.requireNonNull(factory);
    }

    private static final class Holder {
        private static final PaymentService I = new PaymentService(PaymentFactory.getInstance());
    }

    public static PaymentService getInstance() {
        return Holder.I;
    }

    public static PaymentService of(IPaymentFactory factory) {
        return new PaymentService(factory);
    }

    public PaymentResult pay(PaymentRequest request) throws PaymentException, ValidationException {
        IPaymentProcessor processor = factory.getProcessor(request);
        return processor.process(request);
    }
}
