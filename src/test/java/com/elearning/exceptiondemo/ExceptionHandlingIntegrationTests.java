package com.elearning.exceptiondemo;

import com.elearning.exceptiondemo.exception.ResourceNotFoundException;
import com.elearning.exceptiondemo.service.ResourceService;
import com.elearning.exceptiondemo.web.ApiError;
import com.elearning.exceptiondemo.web.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ExceptionHandlingIntegrationTests {

    private final ResourceService resourceService = new ResourceService();
    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    @Test
    void advice_returnsStandardJson_forResourceNotFound() {
        ResponseEntity<ApiError> response = exceptionHandler
                .handleResourceNotFound(new ResourceNotFoundException("Resource abc not found"));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().status());
        assertEquals("Không tìm thấy", response.getBody().message());
    }

    @Test
    void service_throwsResourceNotFound_forMissingResource() {
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> resourceService.getResource("missing-resource"));

        assertEquals("Resource missing-resource not found", exception.getMessage());
    }

    @Test
    void service_returnsContent_forExistingResource() {
        String content = resourceService.getResource("java-101");

        assertEquals("Noi dung bai hoc Java 101", content);
    }
}



