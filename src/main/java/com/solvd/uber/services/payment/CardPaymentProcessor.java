package com.solvd.uber.services.payment;

import com.solvd.uber.enums.PaymentMethod;
import com.solvd.uber.exceptions.PaymentException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.CardInput;
import com.solvd.uber.models.PaymentRequest;
import com.solvd.uber.models.PaymentResult;
import com.solvd.uber.services.interfaces.IPaymentGatewayClient;
import com.solvd.uber.services.interfaces.IPaymentProcessor;
import com.solvd.uber.services.interfaces.ITokenService;

import java.math.BigDecimal;

public class CardPaymentProcessor implements IPaymentProcessor {

    private final ITokenService tokenizationService = BankTokenizationService.getInstance();
    private final IPaymentGatewayClient gateway = MockPaymentGatewayClient.getInstance();

    @Override
    public boolean supports(PaymentRequest req) throws ValidationException {
        if (req == null) throw new ValidationException("PaymentRequest is null");
        return req.getMethod() == PaymentMethod.CARD;
    }

    @Override
    public PaymentResult process(PaymentRequest req) throws PaymentException, ValidationException {
        if (req == null) throw new ValidationException("PaymentRequest is null");
        if (req.getMethod() != PaymentMethod.CARD) throw new ValidationException("Card processor requires method=CARD");
        if (req.getCardNetwork() == null) throw new ValidationException("Card network is required");
        BigDecimal amount = req.getAmount();
        if (amount == null || amount.signum() <= 0) throw new ValidationException("Invalid amount");

        String token = req.getCardToken();
        if (token == null || token.isBlank()) {
            CardInput input = req.getCardInput();
            if (input == null) throw new ValidationException("Either cardToken or cardInput must be provided");
            token = tokenizationService.tokenize(input);
        }

        String txnId = gateway.authorizeAndCapture(token, req.getCardNetwork(), amount);
        return new PaymentResult(true, txnId, "Card payment authorized");
    }
}
