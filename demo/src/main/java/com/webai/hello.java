package com.webai;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/hello")
public class hello extends HttpServlet {
   protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, java.io.IOException {
        //response.getWriter().println("Hello FPT Polytechnic!");
        request.getRequestDispatcher("/hello.jsp").forward(request, response);
    }
}