package com.harshitgaur.spring_framework.helloworld;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class AppHelloWorldString {
    public static void main(String[] args) {
        //1: Launch a Spring Context

        var context = new AnnotationConfigApplicationContext(HelloWorldConfiguration.class);

        //2: Configure the things that we want Spring to manage - @Configuration
        //HelloWorldConfiguration - Configuration
        //name - Bean

        //3: Retrieving beans managed by Spring
        System.out.println(context.getBean("name"));
        System.out.println(context.getBean("age"));
        System.out.println(context.getBean("person"));
        System.out.println(context.getBean("person2MethodCall"));
        System.out.println(context.getBean("person3Parameters"));
        //System.out.println(context.getBean("address")); //This is with the original name
        System.out.println(context.getBean("myAddress"));  //This is with the bean name changed
        //System.out.println(context.getBean(Address.class));
        Arrays.stream(context.getBeanDefinitionNames())
                .forEach(System.out::println);
    }
}
