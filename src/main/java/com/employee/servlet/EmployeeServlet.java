package com.employee.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Employee Directory</h1>");
        out.println("<ul>");
        out.println("<li>John Doe - Developer</li>");
        out.println("<li>Jane Smith - Manager</li>");
        out.println("<li>David Lee - Tester</li>");
        out.println("</ul>");
    }
}
