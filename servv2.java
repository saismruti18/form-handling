package com.sai;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.net.*;

public class servv2 extends HttpServlet {
    public void doGet(HttpServletRequest request,HttpServletResponse response) {

        try {
            String name = request.getParameter("name");
            String city = request.getParameter("city");
            HttpSession ss=request.getSession();
            ss.setAttribute("name", name);
            ss.setAttribute("city", city);
            ss.setMaxInactiveInterval(30);

            System.out.println("Data Arrived");
            System.out.println("Name :"+name);
            System.out.println("City :"+city);

            PrintWriter pw=response.getWriter();
            response.setContentType("text/html");

            pw.println("Data Saved<br>");
            pw.println("name:"+name);
            pw.println("city:"+city);
            pw.println("<a href='/NewProject3/servv3'>Save</a>");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
