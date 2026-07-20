package com.example.concept.autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.concept.autowiring.config.AppConfig;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
   
        Alien alien = context.getBean("alien", Alien.class);
        System.out.println(alien.getAge());
        alien.code();
       
        // ApplicationContext context = new
        // ClassPathXmlApplicationContext("spring.xml"); // create a container
        // Alien obj1 = (Alien) context.getBean("alien1", Alien.class);
        // // obj1.setAge(21); 
        // System.out.println(obj1.getAge());O

        // obj1.code();
        // // Desktop desktop= (Desktop) context.getBean("lap1");
        // // O
        // // Alien obj2 = (Alien) context.getBean("alien1");
        // // System.out.println(obj2.age);
        // // //obj2.code();

    }
}
