package com.example.concept.autowiring;

import org.springframework.stereotype.Component;

@Component("com")
public class Laptop implements Computer {
    //	public Laptop() {
    //		System.out.println("Laptop object created");
    //	}
        
    
        public void compile() {
            System.out.println("Compiling using Laptop");
        }
    }