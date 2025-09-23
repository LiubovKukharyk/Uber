package com.solvd.uber.exceptions;

public class PaymentException extends UberException {
    private static final long serialVersionUID = 4628265637433213043L;
	public PaymentException(String message) { super(message); }
    public PaymentException(String message, Throwable cause) { super(message, cause); }
}