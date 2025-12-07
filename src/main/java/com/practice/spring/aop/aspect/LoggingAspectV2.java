package com.practice.spring.aop.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

//@Aspect
@Component
@Slf4j
public class LoggingAspectV2 {


    @Before("allServiceMethodPointcut()")
    public void beforeServiceMethodCall(JoinPoint joinPoint){
        log.info("Calling before {}", joinPoint.getSignature());
    }

    @After("allServiceMethodPointcut()")
    public void afterServiceMethodCall(JoinPoint joinPoint){
        log.info("Calling after {}", joinPoint.getSignature());
    }
    @AfterReturning(value = "allServiceMethodPointcut()", returning = "obj")
    public void afterServiceMethodCallSuccess(JoinPoint joinPoint, Object obj){
        log.info("Calling after Method Call Success {}", joinPoint.getSignature());
        log.info("returned object {}", obj);
    }
    @AfterThrowing(value = "allServiceMethodPointcut()", throwing = "obj")
    public void afterServiceMethodCallFailure(JoinPoint joinPoint, Object obj){
        log.info("Calling after Method Call Failure  {}", joinPoint.getSignature());
        log.info("exception {}", obj);
    }
    @Pointcut("execution(* com.practice.spring.aop.service.impl.*.*(..))")
    public void allServiceMethodPointcut(){

    }
}
