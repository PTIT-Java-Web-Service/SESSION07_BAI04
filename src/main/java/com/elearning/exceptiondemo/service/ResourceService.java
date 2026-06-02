package com.elearning.exceptiondemo.service;

import com.elearning.exceptiondemo.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ResourceService {

    public String getResource(String resourceId) {
        if (!"java-101".equals(resourceId)) {
            throw new ResourceNotFoundException("Resource " + resourceId + " not found");
        }
        return "Noi dung bai hoc Java 101";
    }
}

