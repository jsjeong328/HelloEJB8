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
        // 기본값 설정 (포트 등은 환경에 맞춰 조절)
        if (providerUrl == null || providerUrl.isEmpty()) providerUrl = "172.21.200.85:22100";

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body><h2>EJB 2 Client (JDK 8 - javax)</h2>");

        // 1. PROVIDER URL 확인 출력
        out.println("<div style='background-color:#f4f4f4; padding:10px; border:1px solid #ccc;'>");
        out.println("<strong>Current Provider URL:</strong> <span style='color:green;'>" + providerUrl + "</span>");
        out.println("</div><br>");

        // 2. IIOP 프로토콜 확인 로직
        if (providerUrl.toLowerCase().startsWith("iiop://")) {
            out.println("<div style='color:white; background-color:darkblue; padding:5px; margin-bottom:10px;'>");
            out.println("<b>[CHECK] IIOP Protocol detected and applied.</b>");
            out.println("</div>");
        }

        out.println("<form>Provider URL: <input type='text' name='url' size='40' value='"+providerUrl+"'>");
        out.println("<input type='submit' value='Call EJB 2'></form>");

        try {
            Hashtable env = new Hashtable();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "jeus.jndi.JNSContextFactory");
            env.put(Context.PROVIDER_URL, providerUrl);
            env.put(Context.SECURITY_PRINCIPAL, "jeus");
            env.put(Context.SECURITY_CREDENTIALS, "jeus");

            InitialContext ctx = new InitialContext(env);

            // EJB 2 Lookup 및 Create
            HelloWorldHome2 home = (HelloWorldHome2) ctx.lookup("HelloWorld2");
            HelloWorld2 ejb = home.create();

            out.println("<h3 style='color:blue;'>Result: " + ejb.sayHello() + "</h3>");
            ctx.close();
        } catch (Exception e) {
            out.println("<hr><b style='color:red;'>Call Failed:</b>");
            out.println("<pre style='color:red; background:#fff5f5; border:1px solid #ffcccc;'>");
            e.printStackTrace(out);
            out.println("</pre>");
        }
        out.println("</body></html>");
    }
}