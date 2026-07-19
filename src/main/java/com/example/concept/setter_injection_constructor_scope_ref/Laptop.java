package com.example.concept.setter_injection_constructor_scope_ref;

public class Laptop {

    private String name;

    void compile(){
        System.out.println("compile");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Laptop [name=" + name + "]";
    }
}
