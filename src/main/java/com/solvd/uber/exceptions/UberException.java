package com.solvd.uber.exceptions;

public class UberException extends Exception {
    private static final long serialVersionUID = 2566536064506692696L;
	public UberException(String message) { super(message); }
    public UberException(String message, Throwable cause) { super(message, cause); }
}