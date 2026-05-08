package com.jeus.ejb3.jdk8;

import javax.ejb.Remote;

@Remote
public interface HelloWorld3 {
    String sayHello();
}