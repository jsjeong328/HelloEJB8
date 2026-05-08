package com.jeus.ejb2;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface HelloWorld2 extends EJBObject {
    String sayHello() throws RemoteException;
}
