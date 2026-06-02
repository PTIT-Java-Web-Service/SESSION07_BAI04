package com.elearning.exceptiondemo.web;

public record ApiError(int status, String message) {
}

