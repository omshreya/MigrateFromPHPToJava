package com.empower.stock.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Error Response Model
 *
 * Standard error response format for all API endpoints.
 * Used to provide consistent error information to clients.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {

    /**
     * HTTP status code (e.g., 400, 404, 409, 500)
     */
    private int status;

    /**
     * Error type/category (e.g., "Bad Request", "Not Found", "Conflict")
     */
    private String error;

    /**
     * Detailed error message
     */
    private String message;

    /**
     * Timestamp when error occurred (milliseconds since epoch)
     */
    private long timestamp;

    /**
     * Constructor with status, error, and message
     * Automatically sets timestamp to current time
     *
     * @param status HTTP status code
     * @param error error type
     * @param message error message
     */
    public ErrorResponse(int status, String error, String message) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }
}
