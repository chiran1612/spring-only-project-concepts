package com.example.concept.setter_injection_constructor_scope_ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring.xml");
        Alien alien = applicationContext.getBean("alien", Alien.class);
        alien.code();
        System.out.println(alien.getAge());
        Laptop lap= applicationContext.getBean("lap1", Laptop.class);
        lap.setName("Asus");
        System.out.println(alien.getLap());

    }
}
