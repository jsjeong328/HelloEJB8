package com.jeus.servlet.jdk8;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.naming.*;
import com.jeus.ejb3.jdk8.*; // EJB 3 인터페이스 임포트
import java.io.*;
import java.util.Hashtable;

public class HelloServlet3 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String providerUrl = req.getParameter("url");
        if (providerUrl == null || providerUrl.isEmpty()) providerUrl = "localhost:19736";

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<html><body><h2>EJB 3 Client (JDK 8 - javax)</h2>");
        out.println("<form>Provider URL: <input type='text' name='url' size='30' value='"+providerUrl+"'><input type='submit' value='Call EJB 3'></form>");

        try {
            Hashtable env = new Hashtable();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "jeus.jndi.JNSContextFactory");
            env.put(Context.PROVIDER_URL, providerUrl);
            env.put(Context.SECURITY_PRINCIPAL, "jeus");
            env.put(Context.SECURITY_CREDENTIALS, "jeus");

            InitialContext ctx = new InitialContext(env);
            // EJB 3는 비즈니스 인터페이스를 바로 lookup
            HelloWorld3 ejb = (HelloWorld3) ctx.lookup("HelloWorld3");

            out.println("<h3 style='color:green;'>Result: " + ejb.sayHello() + "</h3>");
            ctx.close();
        } catch (Exception e) {
            out.println("<hr><pre style='color:red;'>"); e.printStackTrace(out); out.println("</pre>");
        }
        out.println("</body></html>");
    }
}