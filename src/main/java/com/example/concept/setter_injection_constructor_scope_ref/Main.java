package com.example.concept.setter_injection_constructor_scope_ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.concept.autowiring.Desktop;
import com.example.concept.autowiring.config.AppConfig;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

                Alien alien = context.getBean("alien", Alien.class);
        alien.code();
        System.out.println(alien.getAge());


            // Desktop desktop = context.getBean("com2",Desktop.class);
            // desktop.compile();

            // Desktop desktop2 = context.getBean("com2",Desktop.class);
            // desktop2.compile();
        // ApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring.xml");
        // Alien alien = applicationContext.getBean("alien", Alien.class);
        // alien.code();
        // System.out.println(alien.getAge());
        // Laptop lap= applicationContext.getBean("lap1", Laptop.class);
        // lap.setName("Asus");
        // System.out.println(alien.getLap());

    }
}
