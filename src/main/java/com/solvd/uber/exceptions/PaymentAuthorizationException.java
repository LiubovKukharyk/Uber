package com.solvd.uber.exceptions;

public class PaymentAuthorizationException extends PaymentException {
    private static final long serialVersionUID = 3760778879031412648L;
	public PaymentAuthorizationException(String message) { super(message); }
    public PaymentAuthorizationException(String message, Throwable cause) { super(message, cause); }
}