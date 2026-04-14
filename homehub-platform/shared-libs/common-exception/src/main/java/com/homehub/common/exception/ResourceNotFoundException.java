package com.homehub.common.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BaseException {

    public ResourceNotFoundException(String resourceName, Object id) {
        super(resourceName + " not found for id " + id, HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND");
    }
}
