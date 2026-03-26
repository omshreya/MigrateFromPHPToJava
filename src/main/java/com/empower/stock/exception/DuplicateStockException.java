package com.empower.stock.exception;

/**
 * Exception thrown when attempting to create a duplicate stock record
 *
 * This exception is raised when trying to create a stock record
 * for a month that already exists in the database (month is UNIQUE).
 *
 * HTTP Status: 409 Conflict
 *
 * Usage:
 *   throw new DuplicateStockException("Stock already exists for month: Jan-2024");
 */
public class DuplicateStockException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construct exception with message only
     *
     * @param message the exception message
     */
    public DuplicateStockException(String message) {
        super(message);
    }

    /**
     * Construct exception with message and cause
     *
     * @param message the exception message
     * @param cause the root cause
     */
    public DuplicateStockException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construct exception with cause only
     *
     * @param cause the root cause
     */
    public DuplicateStockException(Throwable cause) {
        super(cause);
    }
}
