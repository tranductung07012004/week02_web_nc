package com.api.validation.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ApiResponseDTO<T> {
    
    private boolean success;
    private String message;
    private T data;
    private List<String> errors;
    private LocalDateTime timestamp;
    private int statusCode;
    
    // Constructors
    public ApiResponseDTO() {
        this.timestamp = LocalDateTime.now();
    }
    
    public ApiResponseDTO(boolean success, String message, T data) {
        this();
        this.success = success;
        this.message = message;
        this.data = data;
    }
    
    public ApiResponseDTO(boolean success, String message, T data, int statusCode) {
        this(success, message, data);
        this.statusCode = statusCode;
    }
    
    public ApiResponseDTO(boolean success, String message, List<String> errors, int statusCode) {
        this();
        this.success = success;
        this.message = message;
        this.errors = errors;
        this.statusCode = statusCode;
    }
    
    // Static factory methods
    public static <T> ApiResponseDTO<T> success(T data) {
        return new ApiResponseDTO<>(true, "Operation successful", data, 200);
    }
    
    public static <T> ApiResponseDTO<T> success(String message, T data) {
        return new ApiResponseDTO<>(true, message, data, 200);
    }
    
    public static <T> ApiResponseDTO<T> error(String message, int statusCode) {
        return new ApiResponseDTO<>(false, message, null, statusCode);
    }
    
    public static <T> ApiResponseDTO<T> error(String message, List<String> errors, int statusCode) {
        return new ApiResponseDTO<>(false, message, errors, statusCode);
    }
    
    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    public List<String> getErrors() {
        return errors;
    }
    
    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public int getStatusCode() {
        return statusCode;
    }
    
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
}
