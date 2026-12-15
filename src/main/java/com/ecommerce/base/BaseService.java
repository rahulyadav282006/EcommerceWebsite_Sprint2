package com.ecommerce.base;

public abstract class BaseService {
    public abstract String getModuleName();

    protected boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
