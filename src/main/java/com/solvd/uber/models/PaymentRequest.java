
package com.solvd.uber.models;

import com.solvd.uber.enums.PaymentMethod;
import com.solvd.uber.enums.CardNetwork;

import java.math.BigDecimal;

public class PaymentRequest {
    private BigDecimal amount;
    private PaymentMethod method;


    private CardNetwork cardNetwork;
    private String cardHolder;
    private String maskedPan; // "4111 **** **** 1111" 
    private String expiry;    // "MM/YY"
    private String cvv;       

  
    private Long rideId;
    private Long payerAccountId;

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    public CardNetwork getCardNetwork() { return cardNetwork; }
    public void setCardNetwork(CardNetwork cardNetwork) { this.cardNetwork = cardNetwork; }
    public String getCardHolder() { return cardHolder; }
    public void setCardHolder(String cardHolder) { this.cardHolder = cardHolder; }
    public String getMaskedPan() { return maskedPan; }
    public void setMaskedPan(String maskedPan) { this.maskedPan = maskedPan; }
    public String getExpiry() { return expiry; }
    public void setExpiry(String expiry) { this.expiry = expiry; }
    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }
    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
    public Long getPayerAccountId() { return payerAccountId; }
    public void setPayerAccountId(Long payerAccountId) { this.payerAccountId = payerAccountId; }
}
