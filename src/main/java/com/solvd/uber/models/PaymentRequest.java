package com.solvd.uber.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.solvd.uber.enums.CardNetwork;
import com.solvd.uber.enums.PaymentMethod;

import java.math.BigDecimal;

public class PaymentRequest {
    private BigDecimal amount;
    private PaymentMethod method;

    private CardNetwork cardNetwork;
    private String cardToken;
    @JsonIgnore private CardInput cardInput;

    private Long rideId;
    private Long payerAccountId;

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    public CardNetwork getCardNetwork() { return cardNetwork; }
    public void setCardNetwork(CardNetwork cardNetwork) { this.cardNetwork = cardNetwork; }
    public String getCardToken() { return cardToken; }
    public void setCardToken(String cardToken) { this.cardToken = cardToken; }
    public CardInput getCardInput() { return cardInput; }
    public void setCardInput(CardInput cardInput) { this.cardInput = cardInput; }
    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
    public Long getPayerAccountId() { return payerAccountId; }
    public void setPayerAccountId(Long payerAccountId) { this.payerAccountId = payerAccountId; }
}
