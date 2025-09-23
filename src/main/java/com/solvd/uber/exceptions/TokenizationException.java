package com.solvd.uber.exceptions;

public class TokenizationException extends PaymentException {
    private static final long serialVersionUID = -2853970091213994130L;
	public TokenizationException(String message) { super(message); }
    public TokenizationException(String message, Throwable cause) { super(message, cause); }
}