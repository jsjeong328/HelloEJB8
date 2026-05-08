package com.jeus.ejb3.jdk21;

import jakarta.ejb.Stateless;

@Stateless(mappedName = "HelloWorld3")
public class HelloWorldBean3 implements HelloWorld3 {
    @Override
    public String sayHello() {
        return "Hello from EJB 3 (JDK 21 - jakarta)!";
    }
}