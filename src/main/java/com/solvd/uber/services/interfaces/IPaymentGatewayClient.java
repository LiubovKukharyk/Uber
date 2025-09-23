package com.solvd.uber.services.interfaces;

import com.solvd.uber.enums.CardNetwork;
import com.solvd.uber.exceptions.PaymentAuthorizationException;

import java.math.BigDecimal;

public interface IPaymentGatewayClient {
    String authorizeAndCapture(String cardToken, CardNetwork network, BigDecimal amount)
            throws PaymentAuthorizationException;
}
