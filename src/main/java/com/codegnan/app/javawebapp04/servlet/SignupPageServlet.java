package com.codegnan.app.javawebapp04.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class SignupPageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String dateOfBirth = req.getParameter("dateOfBirth");
        String email = req.getParameter("email");
        String password = req.getParameter("pass");
        String country = req.getParameter("country");
        String gender = req.getParameter("gender");
        String[] preferences = req.getParameterValues("preference");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>SignupPageServlet</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>SignupPageServlet</h1>");
        out.println("<p>First Name: " + firstName + "</p>");
        out.println("<p>Last Name: " + lastName + "</p>");
        out.println("<p>Date of Birth: " + dateOfBirth + "</p>");
        out.println("<p>Email: " + email + "</p>");
        out.println("<p>Password: " + password + "</p>");
        out.println("<p>Country: " + country + "</p>");
        out.println("<p>Gender: " + gender + "</p>");
        out.println("Receive updates through");
        for(String preference : preferences){
            out.println("<p>" + "Preferences: " + preference + "</p>");
        }
        out.println("</body>");
        out.println("</html>");

    }
}
