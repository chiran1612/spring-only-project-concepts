package com.example.concept.autowiring.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.example.concept.autowiring.Alien;
import com.example.concept.autowiring.Computer;
import com.example.concept.autowiring.Desktop;
import com.example.concept.autowiring.Laptop;

@Configuration
@ComponentScan("com.example.concept")
public class AppConfig {

    // // @Bean
    // // public Alien alien(@Qualifier("desktop1") @Autowired Computer comp) {
    // // Alien alien = new Alien();
    // // alien.setAge(11);
    // // alien.setComp(comp);
    // // return alien;
    // // }
    // @Bean
    // public Alien alien(@Autowired Computer comp) {
    //     Alien alien = new Alien();
    //     alien.setAge(11);
    //     alien.setComp(comp);
    //     return alien;
    // }

    // @Bean(name = { "com2", "desktop1" })
    // // @Scope("prototype")
    // public Desktop desktop() {
    //     return new Desktop();
    // }

    // // @Scope("prototype")
    // @Bean
    // @Primary
    // public Laptop laptop() {
    //     return new Laptop();
    // }

}
