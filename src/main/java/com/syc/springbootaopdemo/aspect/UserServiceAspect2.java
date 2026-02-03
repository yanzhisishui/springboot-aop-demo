package com.syc.springbootaopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UserServiceAspect2 {

    @Before("execution(* com.syc.springaidemo.service.EventListenerTestService1.listenerTestPublish1())")
    public void before(){
        System.out.println("before test1!");
    }
}
