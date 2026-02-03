package com.syc.springbootaopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UserServiceAspect {

    @Before("execution(* com.syc.springaidemo.aspect.UserService.test1())")
    public void before(){
        System.out.println("before test1!");
    }
}
