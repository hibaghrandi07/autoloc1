package com.example.autoloc1.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;
@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Pointcut("execution(* com.example.autoloc1.services.*.*(..))")
    public void serviceMethods() {}
    @Before("serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("[LOGGING ASPECT - BEFORE] Méthode appelée : {} | Paramètres : {}",
                methodName,
                args != null && args.length > 0 ? Arrays.toString(args) : "Aucun paramètre");
    }
    @After("serviceMethods()")
    public void logAfter(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        log.info("[LOGGING ASPECT - AFTER] Fin d'exécution de la méthode : {}", methodName);
    }
}
