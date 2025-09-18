package com.wipro.bank.exception;

public class BankValidationException extends Exception {
    private static final long serialVersionUID = 1L;

    public BankValidationException() {
        super("Invalid data");
    }

    public BankValidationException(String message) {
        super(message);
    }
}
