package com.solvd.uber.exceptions;

public class ProcessorNotFoundException extends PaymentException {
    private static final long serialVersionUID = 1869994936396138088L;

	public ProcessorNotFoundException(String key) { super("No payment processor for: " + key); }
}