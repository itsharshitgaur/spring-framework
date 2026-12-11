package com.harshitgaur.spring_framework.helloworld;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

record Person(String name, int age, Address address) { }
record Address(String city, String state) { }

@Configuration
public class HelloWorldConfiguration {

    @Bean
    public String name(){
        return "Harshit";
    }

    @Bean
    public int age(){
        return 23;
    }

    @Bean
    public Person person(){
        return new Person("Ravi", 20, new Address("Bareilly", "UP"));
    }

    @Bean                                       //Using Existing Beans name & age and method Address
    public Person person2MethodCall(){
        return new Person(name(), age(), address());
    }

    @Bean                                       //Using Existing Beans name & age and method Address
    public Person person3Parameters(String name, int age, Address myAddress){
        return new Person(name, age, myAddress);
    }

    @Bean
    public Person person4Parameters(String name, int age, Address address){
        return new Person(name, age, address);
    }

    @Bean (name = "myAddress")
    @Primary
    public Address address(){
        return new Address("Bengaluru", "Karnataka");
    }

    @Bean (name = "address3")
    public Address myAddress(){
        return new Address("Noida", "UP");
    }

}
