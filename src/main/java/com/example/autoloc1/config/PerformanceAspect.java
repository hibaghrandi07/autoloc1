package com.example.autoloc1.config;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
@Aspect
@Component
@Slf4j
public class PerformanceAspect {
    @Pointcut("execution(* com.example.autoloc1.services.*.*(..))")
    public void serviceMethods() {}
    @Around("serviceMethods()")
    public Object profileMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().toShortString();
        long startTime = System.currentTimeMillis();
        try {
            return proceedingJoinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            log.info("[PERFORMANCE ASPECT] Méthode : {} | Temps d'exécution : {} ms", methodName, executionTime);
            if (executionTime > 1000) {
                log.warn("[PERFORMANCE ALERT] ⚠️ La méthode {} a dépassé le seuil de 1000 ms avec un temps de : {} ms !",
                        methodName, executionTime);
            }
        }
    }
}
