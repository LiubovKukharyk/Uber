
package com.solvd.uber.services;

import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentFactory;
import com.solvd.uber.services.interfaces.IPaymentProcessor;

import java.util.Objects;

public final class PaymentService {

    private final IPaymentFactory factory;

    private PaymentService(IPaymentFactory factory) {
        this.factory = Objects.requireNonNull(factory);
    }

    private static final class Holder {
        private static final PaymentService INSTANCE = new PaymentService(PaymentFactory.getInstance());
    }
    public static PaymentService getInstance() {
        return Holder.INSTANCE;
    }

    public static PaymentService of(IPaymentFactory factory) {
        return new PaymentService(factory);
    }

    public PaymentResult pay(PaymentRequest request) {
        IPaymentProcessor processor = factory.getProcessor(request);
        return processor.process(request);
    }
}
