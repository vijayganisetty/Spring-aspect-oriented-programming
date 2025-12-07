package com.practice.spring.aop.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ValidationAspect {


    @Pointcut("execution(* com.practice.spring.aop.service.impl.ShipmentTrackingImpl.shipmentProcessing(..))")
    public void validateMethodPointcut() {
    }

    @Around("validateMethodPointcut()")
    public Object aroundMethodCall(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object args[] = proceedingJoinPoint.getArgs();

        int orderId = (int)args[0];

        if(orderId >0){
            log.info("orderId is  valid "+ orderId);
            return proceedingJoinPoint.proceed();
        }
        return "Can not call with negative order ID "+orderId;
    }

    @Pointcut("execution(* com.practice.spring.aop.service.impl.*.*(..))")
    public void allMethods() {
    }

    @Around("allMethods()")
    public void timeTaken(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        log.info("Methode execution started");
        Long startTime = System.currentTimeMillis();

        proceedingJoinPoint.proceed();

        Long endTime = System.currentTimeMillis();

        log.info("time taken to run the methods is : {}",endTime-startTime);
    }

}
