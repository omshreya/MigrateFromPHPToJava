package com.empower.stock.exception;

/**
 * Exception thrown when attempting to create a duplicate company record
 *
 * This exception is raised when trying to create a company record
 * with a symbol that already exists in the database (symbol is UNIQUE).
 *
 * HTTP Status: 409 Conflict
 *
 * Usage:
 *   throw new DuplicateCompanyException("Company with symbol MRF already exists");
 */
public class DuplicateCompanyException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construct exception with message only
     *
     * @param message the exception message
     */
    public DuplicateCompanyException(String message) {
        super(message);
    }

    /**
     * Construct exception with message and cause
     *
     * @param message the exception message
     * @param cause the root cause
     */
    public DuplicateCompanyException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construct exception with cause only
     *
     * @param cause the root cause
     */
    public DuplicateCompanyException(Throwable cause) {
        super(cause);
    }
}
