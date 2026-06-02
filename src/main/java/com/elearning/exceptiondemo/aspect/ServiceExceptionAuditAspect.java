package com.elearning.exceptiondemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionAuditAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceExceptionAuditAspect.class);

    @AfterThrowing(pointcut = "execution(* com.elearning.exceptiondemo.service..*(..))", throwing = "exception")
    public void auditServiceException(JoinPoint joinPoint, Throwable exception) {
        String method = joinPoint.getSignature().toShortString();
        LOGGER.error("AUDIT_SERVICE_EXCEPTION method={} message={}", method, exception.getMessage(), exception);
    }
}

