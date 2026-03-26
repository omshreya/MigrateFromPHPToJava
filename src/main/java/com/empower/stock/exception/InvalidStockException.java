package com.empower.stock.exception;

/**
 * Exception thrown when stock data validation fails
 *
 * This exception is raised when stock data does not meet validation requirements:
 * - Invalid numeric fields (prices, volume)
 * - Price relationships violated (low > open, open > high, etc.)
 * - Missing required fields (month, company)
 * - Invalid field values
 *
 * HTTP Status: 400 Bad Request
 *
 * Examples:
 *   throw new InvalidStockException("Open price must be greater than 0");
 *   throw new InvalidStockException("Low price cannot be greater than High price");
 *   throw new InvalidStockException("Month cannot be null or empty");
 */
public class InvalidStockException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construct exception with message only
     *
     * @param message the exception message describing validation error
     */
    public InvalidStockException(String message) {
        super(message);
    }

    /**
     * Construct exception with message and cause
     *
     * @param message the exception message describing validation error
     * @param cause the root cause
     */
    public InvalidStockException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construct exception with cause only
     *
     * @param cause the root cause
     */
    public InvalidStockException(Throwable cause) {
        super(cause);
    }
}
