package com.solvd.uber.exceptions;

public class AccountNotFoundException extends NotFoundException {
    private static final long serialVersionUID = -6949881709617867999L;

	public AccountNotFoundException(long accountId) { super("Account not found: " + accountId); }
}