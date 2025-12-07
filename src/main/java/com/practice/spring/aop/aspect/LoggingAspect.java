package com.practice.spring.aop.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//@Aspect
@Component
@Slf4j
public class LoggingAspect {


    @Before("execution(* com.practice.spring.aop.service.impl.ShipmentTrackingImpl.*(..))")
    public void aspectBeforeShipmentServiceMethods(JoinPoint joinPoint){
        log.info("Before Method call {}", joinPoint.getSignature());
        log.info("Before Method call {}", joinPoint.getKind());
    }

    @Before("within(com.practice.spring.aop..*)")
    public void beforeServiceCall(JoinPoint joinPoint){
        log.info("Service call {}", joinPoint.getSignature());
    }

    @Before("@annotation(org.springframework.transaction.annotation.Transactional)")
    public void beforeAnnotation(){
        log.info("Transactional annotation is used ");
    }

    @Before("@annotation(com.practice.spring.aop.annotation.MyAnnotation)")
    public void ownAnnotation(){
        log.info("own annotation is used ");
    }

}
