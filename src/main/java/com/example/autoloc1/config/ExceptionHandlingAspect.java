package com.example.autoloc1.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {
    @Pointcut("execution(* com.example.autoloc1.services.*.*(..))")
    public void serviceMethods() {}
    @AfterThrowing(pointcut = "serviceMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().getName();
        String exceptionType = ex.getClass().getName();
        String errorMessage = ex.getMessage();

        log.error("[EXCEPTION HANDLING ASPECT] ❌ Exception interceptée dans la méthode : {}", methodName);
        log.error("[EXCEPTION HANDLING ASPECT] -> Type de l'exception : {}", exceptionType);
        log.error("[EXCEPTION HANDLING ASPECT] -> Message d'erreur    : {}", errorMessage);
    }
}
