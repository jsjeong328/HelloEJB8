package com.jeus.ejb2;
import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import javax.ejb.CreateException;

public interface HelloWorldHome2 extends EJBHome {
    HelloWorld2 create() throws RemoteException, CreateException;
}