package com.example.concept.autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class Alien {
	@Value("21")
	private int age;
	// @Autowired
	// @Qualifier("laptop")
	private Computer comp;
	
	public Alien() {
		System.out.println("Object Created");
	}

	// Used when spring.xml has autowire="constructor".
	public Alien(Computer comp) {
		System.out.println("Used when spring.xml has autowire=\"constructor\".");
		this.comp = comp;
	}
	

	public Alien(Laptop comp) {
		System.out.println("  LAPTOP Used when spring.xml has autowire=\"constructor\".");
		this.comp = comp;
	} 
//	@ConstructorProperties({"age","lap"})
//	public Alien(int age,Computer lap) {
//		System.out.println("Para Constructor Called");
//		this.age = age;
//		this.lap = lap;
//	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {    // Setter Injection
		// System.out.println("Setter called");
		this.age = age;
	}
	
	public Computer getComp() {
		return comp;
	}
	
	@Autowired
	@Qualifier("com")
	public void setComp(Computer comp) {
		this.comp = comp;
	}
	
	public void code() {
		System.out.println("Coding");
		comp.compile();
	}
	
}
