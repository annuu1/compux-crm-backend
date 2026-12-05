package com.crm.backend.common.response;

public class ApiStatus{
    private boolean isValid;
    private int statusCode;
    private String message;
    
    public ApiStatus(boolean isValid, int statusCode, String message){
        this.isValid = isValid;
        this.statusCode = statusCode;
        this.message = message;
    }
    
    public boolean isValid() {
    return isValid;
    }
    
    public int getStatusCode() {
        return statusCode;
    }
    
    public String getMessage() {
        return message;
    }
}