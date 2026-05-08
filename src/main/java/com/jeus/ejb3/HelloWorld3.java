package com.jeus.ejb3;

import javax.ejb.Remote;

@Remote
public interface HelloWorld3 {
    String sayHello();
}