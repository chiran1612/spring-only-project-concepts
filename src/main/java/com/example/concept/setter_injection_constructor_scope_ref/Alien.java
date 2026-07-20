package com.example.concept.setter_injection_constructor_scope_ref;

import java.beans.ConstructorProperties;

/**
 * Alien
 */
public class Alien {

    private int age;
    private Laptop lap;

    void code() {
        System.out.println("coding");
    }

    public Alien() {
        System.out.println("Object created ALien");
        System.out.println(age);
        System.out.println(lap);

    }

    @ConstructorProperties({ "age", "lap" })
    public Alien(int age, Laptop lap) {
        System.out.println("Para CInstructor Called");
        this.age = age;
        this.lap = lap;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("this is setter");
        this.age = age;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }
}
