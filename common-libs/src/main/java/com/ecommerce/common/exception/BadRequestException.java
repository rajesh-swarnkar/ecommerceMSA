package com.ecommerce.common.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }

    public static class ErrorResponse {

        private String message;
        private int status;
        private long timestamp;
        private String path;
        private String correlationId;

        public ErrorResponse(String message, int status, String path, String correlationId) {
            this.message = message;
            this.status = status;
            this.timestamp = System.currentTimeMillis();
            this.path = path;
            this.correlationId = correlationId;
        }

        public String getCorrelationId() {
            return correlationId;
        }

        public String getMessage() {
            return message;
        }

        public String getPath() {
            return path;
        }

        public int getStatus() {
            return status;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }
}