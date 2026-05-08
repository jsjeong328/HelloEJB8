package com.jeus.ejb2.jdk21;

import jakarta.ejb.Stateless;
import jakarta.ejb.SessionContext;
import jakarta.annotation.PostConstruct; // ejbCreate 대용

@Stateless
public class HelloWorldBean2 { // implements SessionBean 제거 (중요!)

    public String sayHello() {
        return "Hello from EJB 2 Style (JDK 21 - Jakarta)!";
    }

    // EJB 2 스타일의 라이프사이클 메서드들
    @PostConstruct
    public void ejbCreate() {
        System.out.println("EJB 2 Style Create");
    }

    public void setSessionContext(SessionContext ctx) {
        // 인터페이스는 없어도 메서드는 정의 가능
    }

    public void ejbRemove() {}
}