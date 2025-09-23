
package com.solvd.uber.services.payment;

import com.solvd.uber.exceptions.ProcessorNotFoundException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.services.interfaces.IPaymentFactory;
import com.solvd.uber.services.interfaces.IPaymentProcessor;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class PaymentFactory implements IPaymentFactory {
    private final Map<String, IPaymentProcessor> registry = new ConcurrentHashMap<>();

    private PaymentFactory() {
        register("CASH", new CashPaymentProcessor());
        register("CARD", new CardPaymentProcessor());
    }

    private static final class Holder { private static final PaymentFactory I = new PaymentFactory(); }
    public static PaymentFactory getInstance() { return Holder.I; }

    public void register(String key, IPaymentProcessor processor) {
        registry.put(Objects.requireNonNull(key), Objects.requireNonNull(processor));
    }

    @Override
    public IPaymentProcessor getProcessor(PaymentRequest request) throws ProcessorNotFoundException, ValidationException {
        if (request == null || request.getMethod() == null)
            throw new ValidationException("Payment method is required");
        IPaymentProcessor p = registry.get(request.getMethod().name());
        if (p == null) throw new ProcessorNotFoundException(request.getMethod().name());
        if (!p.supports(request)) throw new ValidationException("Processor doesn't support given request");
        return p;
    }
}
