package com.empower.stock.exception;

/**
 * Exception thrown when a stock record is not found
 *
 * This exception is raised when attempting to retrieve a stock
 * that does not exist in the database by month or ID.
 *
 * HTTP Status: 404 Not Found
 *
 * Usage:
 *   throw new StockNotFoundException("Stock not found for month: Jan-2024");
 */
public class StockNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construct exception with message only
     *
     * @param message the exception message
     */
    public StockNotFoundException(String message) {
        super(message);
    }

    /**
     * Construct exception with message and cause
     *
     * @param message the exception message
     * @param cause the root cause
     */
    public StockNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construct exception with cause only
     *
     * @param cause the root cause
     */
    public StockNotFoundException(Throwable cause) {
        super(cause);
    }
}

