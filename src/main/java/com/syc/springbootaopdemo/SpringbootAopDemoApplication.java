package com.syc.springbootaopdemo;

import com.syc.springbootaopdemo.aspect.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringbootAopDemoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(SpringbootAopDemoApplication.class, args);
        UserService bean = context.getBean(UserService.class);
        bean.test1();
        System.out.println(bean.getClass());
    }

}
