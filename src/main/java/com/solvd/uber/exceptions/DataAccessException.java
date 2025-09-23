package com.solvd.uber.exceptions;

public class DataAccessException extends UberException {
    private static final long serialVersionUID = -2224515523414717831L;

	public DataAccessException(String message, Throwable cause) { super(message, cause); }
}