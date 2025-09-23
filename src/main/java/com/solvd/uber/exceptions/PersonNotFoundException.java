package com.solvd.uber.exceptions;

public class PersonNotFoundException extends NotFoundException {
    private static final long serialVersionUID = -4359724286072403331L;

	public PersonNotFoundException(long personId) { super("Person not found: " + personId); }
}