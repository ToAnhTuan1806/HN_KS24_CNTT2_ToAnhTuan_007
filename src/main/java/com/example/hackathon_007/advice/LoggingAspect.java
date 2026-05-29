package com.example.hackathon_007.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Pointcut("execution(* com.example.hackathon_007.service.impl.RoomServiceImpl.create(..)) || " +
            "execution(* com.example.hackathon_007.service.impl.RoomServiceImpl.update*(..))")
    public void medicationWriteMethods() {}

    @Before("medicationWriteMethods()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("LOG: Co luong du lieu chuan bi goi vao he thong tai Method: {}()", methodName);
    }
}
