package com.empower.stock.exception;

/**
 * Exception thrown when a company record is not found
 *
 * This exception is raised when attempting to retrieve a company
 * that does not exist in the database by ID or symbol.
 *
 * HTTP Status: 404 Not Found
 *
 * Usage:
 *   throw new CompanyNotFoundException("Company with ID 1 not found");
 */
public class CompanyNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construct exception with message only
     *
     * @param message the exception message
     */
    public CompanyNotFoundException(String message) {
        super(message);
    }

    /**
     * Construct exception with message and cause
     *
     * @param message the exception message
     * @param cause the root cause
     */
    public CompanyNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construct exception with cause only
     *
     * @param cause the root cause
     */
    public CompanyNotFoundException(Throwable cause) {
        super(cause);
    }
}
