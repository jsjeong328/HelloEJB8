package com.jeus.ejb2.jdk21;

import jakarta.ejb.EJBHome;
import jakarta.ejb.CreateException;
import java.rmi.RemoteException;

public interface HelloWorldHome2 extends EJBHome {
    HelloWorld2 create() throws RemoteException, CreateException;
}