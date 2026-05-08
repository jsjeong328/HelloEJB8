package com.jeus.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.naming.*;

import com.jeus.ejb2.HelloWorld2;
import com.jeus.ejb2.HelloWorldHome2;

import java.io.*;
import java.util.Hashtable;

public class HelloServlet2 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String providerUrl = req.getParameter("url");
        if (providerUrl == null || providerUrl.isEmpty()) providerUrl = "localhost:19736";

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<html><body><h2>EJB 2 Client (JDK 8 - javax)</h2>");
        out.println("<form>Provider URL: <input type='text' name='url' size='30' value='"+providerUrl+"'><input type='submit' value='Call EJB 2'></form>");

        try {
            Hashtable env = new Hashtable();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "jeus.jndi.JNSContextFactory");
            env.put(Context.PROVIDER_URL, providerUrl);
            env.put(Context.SECURITY_PRINCIPAL, "jeus");
            env.put(Context.SECURITY_CREDENTIALS, "jeus");

            InitialContext ctx = new InitialContext(env);
            // EJB 2는 Home 객체를 lookup 한 뒤 create()를 호출해야 함
            HelloWorldHome2 home = (HelloWorldHome2) ctx.lookup("HelloWorld2");
            HelloWorld2 ejb = home.create();

            out.println("<h3 style='color:blue;'>Result: " + ejb.sayHello() + "</h3>");
            ctx.close();
        } catch (Exception e) {
            out.println("<hr><pre style='color:red;'>"); e.printStackTrace(out); out.println("</pre>");
        }
        out.println("</body></html>");
    }
}