package com.solvd.uber.services.payment;

import com.solvd.uber.enums.CardNetwork;
import com.solvd.uber.exceptions.PaymentAuthorizationException;
import com.solvd.uber.services.interfaces.IPaymentGatewayClient;

import java.math.BigDecimal;
import java.util.UUID;

public final class MockPaymentGatewayClient implements IPaymentGatewayClient {
    private MockPaymentGatewayClient() {}
    private static final class Holder { private static final MockPaymentGatewayClient I = new MockPaymentGatewayClient(); }
    public static MockPaymentGatewayClient getInstance() { return Holder.I; }

    @Override
    public String authorizeAndCapture(String cardToken, CardNetwork network, BigDecimal amount)
            throws PaymentAuthorizationException {
        if (cardToken == null || cardToken.isBlank()) throw new PaymentAuthorizationException("Missing card token");
        if (amount == null || amount.signum() <= 0) throw new PaymentAuthorizationException("Invalid amount");
        return "txn_" + network + "_" + UUID.randomUUID();
    }
}
