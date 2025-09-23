package com.solvd.uber.services;

import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.services.interfaces.IPaymentFactory;
import com.solvd.uber.services.interfaces.IPaymentProcessor;
import com.solvd.uber.services.payment.CardPaymentProcessor;
import com.solvd.uber.services.payment.CashPaymentProcessor;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class PaymentFactory implements IPaymentFactory {

    private final Map<String, IPaymentProcessor> registry = new ConcurrentHashMap<>();

    private PaymentFactory() {
        
        register("CASH", new CashPaymentProcessor());
        register("CARD", new CardPaymentProcessor());
    }

    private static final class Holder {
        private static final PaymentFactory INSTANCE = new PaymentFactory();
    }
    public static PaymentFactory getInstance() {
        return Holder.INSTANCE;
    }

    public void register(String key, IPaymentProcessor processor) {
        registry.put(Objects.requireNonNull(key), Objects.requireNonNull(processor));
    }

    @Override
    public IPaymentProcessor getProcessor(PaymentRequest request) {
        if (request == null || request.getMethod() == null) {
            throw new IllegalArgumentException("PaymentRequest or method is null");
        }
        IPaymentProcessor p = registry.get(request.getMethod().name());
        if (p == null) {
            throw new IllegalStateException("No processor for method: " + request.getMethod());
        }
        try {
			if (!p.supports(request)) {
			    throw new IllegalArgumentException("Processor can't handle given request details");
			}
		} catch (ValidationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return p;
    }
}
