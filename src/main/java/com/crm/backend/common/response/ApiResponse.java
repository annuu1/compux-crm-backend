package com.crm.backend.common.response;

public class ApiResponse<T> {

    private ApiStatus status;
    private T data;

    public ApiResponse(ApiStatus status, T data) {
        this.status = status;
        this.data = data;
    }

    public ApiStatus getStatus() {
        return status;
    }

    public T getData() {
        return data;
    }
}