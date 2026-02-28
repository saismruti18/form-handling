package com.sai;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class servv3 extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        // Get Session
        HttpSession ss = request.getSession();

        String name = (String) ss.getAttribute("name");
        String city = (String) ss.getAttribute("city");

        // Null checking
        if (name == null)
            name = "Not available";

        if (city == null)
            city = "Not available";

        // Console Output
        System.out.println("Data Arrived");
        System.out.println("Name : " + name);
        System.out.println("City : " + city);

        // HTML Response
        pw.println("<html>");
        pw.println("<body>");

        pw.println("<h2>Data Saved</h2>");
        pw.println("Name : " + name + "<br>");
        pw.println("City : " + city + "<br><br>");

        pw.println("<form action='/NewProject3/index.html'>");
        pw.println("<button type='submit'>OK</button>");
        pw.println("</form>");

        pw.println("</body>");
        pw.println("</html>");
    }
}