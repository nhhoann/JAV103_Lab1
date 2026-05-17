package com.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/login/form", "/login/check"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String path = req.getServletPath();
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if ("/login/form".equals(path)) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("  <meta charset='UTF-8'>");
            out.println("  <title>Login Form</title>");
            out.println("  <style>");
            out.println("    body { font-family: Arial, sans-serif; max-width: 500px; margin: 40px auto; }");
            out.println("    label { display: block; margin-top: 12px; font-weight: bold; }");
            out.println("    input, select { margin-top: 4px; }");
            out.println("    button { margin-top: 20px; padding: 8px 20px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }");
            out.println("  </style>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <h2>Login Form</h2>");
            out.println("  <form action='" + req.getContextPath() + "/login/check' method='post'>");
            out.println("    <label>Username:</label>");
            out.println("    <input type='text' name='username' required>");
            out.println("    <label>Password:</label>");
            out.println("    <input type='password' name='password' required>");
            out.println("    <label>Gender:</label>");
            out.println("    <input type='radio' name='gender' value='Nam'> Nam");
            out.println("    <input type='radio' name='gender' value='Nữ'> Nữ");
            out.println("    <input type='radio' name='gender' value='Khác'> Khác");
            out.println("    <label>Hobbies:</label>");
            out.println("    <input type='checkbox' name='hobbies' value='Đọc sách'> Đọc sách");
            out.println("    <input type='checkbox' name='hobbies' value='Chơi game'> Chơi game");
            out.println("    <input type='checkbox' name='hobbies' value='Nấu ăn'> Nấu ăn");
            out.println("    <input type='checkbox' name='hobbies' value='Traveling'> Du lịch");
            out.println("    <label>City:</label>");
            out.println("    <select name='city'>");
            out.println("      <option value='Hanoi'>Hà Nội</option>");
            out.println("      <option value='HCM'>TP. Hồ Chí Minh</option>");
            out.println("      <option value='Danang'>Đà Nẵng</option>");
            out.println("      <option value='Hue'>Huế</option>");
            out.println("    </select>");
            out.println("    <br><br>");
            out.println("    <button type='submit'>Submit</button>");
            out.println("  </form>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String gender   = req.getParameter("gender");
        String city     = req.getParameter("city");

        String[] hobbies = req.getParameterValues("hobbies");
        String hobbiesStr = "Không chọn";
        if (hobbies != null) {
            hobbiesStr = String.join(", ", hobbies);
        }

        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>Result</title>");
        out.println("<style>");
        out.println("  body { font-family: Arial; max-width: 600px; margin: 40px auto; }");
        out.println("  table { border-collapse: collapse; width: 100%; }");
        out.println("  th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }");
        out.println("  th { background: #007bff; color: white; }");
        out.println("  .error { color: red; font-weight: bold; }");
        out.println("  .success { color: green; font-weight: bold; }");
        out.println("</style></head><body>");

        out.println("<h2>Kết quả đăng nhập</h2>");

        if (!"123".equals(password)) {
            out.println("<p class='error'>Sai password! Vui lòng thử lại.</p>");
        } else {
            out.println("<p class='success'>Đăng nhập thành công!</p>");
        }

        out.println("<table>");
        out.println("  <tr><th>Trường</th><th>Giá trị</th></tr>");
        out.println("  <tr><td>Username</td><td>" + username + "</td></tr>");
        out.println("  <tr><td>Password</td><td>***</td></tr>");
        out.println("  <tr><td>Gender</td><td>" + gender + "</td></tr>");
        out.println("  <tr><td>Hobbies</td><td>" + hobbiesStr + "</td></tr>");
        out.println("  <tr><td>City</td><td>" + city + "</td></tr>");
        out.println("</table>");
        out.println("<br><a href='" + req.getContextPath() + "/login/form'>← Quay lại form</a>");
        out.println("</body></html>");
    }
}