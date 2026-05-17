package com.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(urlPatterns = {"/product/index", "/product/create", "/product/edit/*", "/product/delete/*"})
public class ProductServlet extends HttpServlet {

    private static final List<Product> products = new ArrayList<Product>();
    private static int idCounter = 3;

    @Override
    public void init() {
        products.add(new Product(1, "iPhone 17 Pro Max", 36000000, "Electronics"));
        products.add(new Product(2, "Macbook Air M1", 19000000, "Electronics"));
        products.add(new Product(3, "Tui xach Chanel", 50000000, "Fashion"));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");
        String path = req.getServletPath();

        if ("/product/index".equals(path)) {
            showIndex(req, resp);

        } else if ("/product/create".equals(path)) {
            showCreateForm(req, resp);

        } else if ("/product/edit".equals(path)) {
            String idStr = req.getPathInfo();
            if (idStr == null || idStr.equals("/")) {
                resp.sendRedirect(req.getContextPath() + "/product/index");
                return;
            }
            idStr = idStr.substring(1);
            showEditForm(req, resp, idStr);

        } else if ("/product/delete".equals(path)) {
            String idStr = req.getPathInfo();
            if (idStr == null || idStr.equals("/")) {
                resp.sendRedirect(req.getContextPath() + "/product/index");
                return;
            }
            idStr = idStr.substring(1);
            deleteProduct(req, resp, idStr);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String path = req.getServletPath();

        if ("/product/create".equals(path)) {
            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String category = req.getParameter("category");
            idCounter++;
            products.add(new Product(idCounter, name, price, category));
            resp.sendRedirect(req.getContextPath() + "/product/index");

        } else if ("/product/edit".equals(path)) {
            String idStr = req.getPathInfo();
            if (idStr != null) idStr = idStr.substring(1);
            int id = Integer.parseInt(idStr);

            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String category = req.getParameter("category");

            for (Product p : products) {
                if (p.getId() == id) {
                    p.setName(name);
                    p.setPrice(price);
                    p.setCategory(category);
                    break;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/product/index");
        }
    }

    private void showIndex(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        PrintWriter out = resp.getWriter();
        String ctx = req.getContextPath();

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
        out.println("<title>Product List</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;max-width:800px;margin:40px auto}");
        out.println("table{border-collapse:collapse;width:100%}");
        out.println("th,td{border:1px solid #ccc;padding:10px;text-align:left}");
        out.println("th{background:#343a40;color:white}");
        out.println("tr:hover{background:#f5f5f5}");
        out.println(".btn{padding:5px 10px;border:none;border-radius:4px;cursor:pointer;text-decoration:none;font-size:13px}");
        out.println(".btn-edit{background:#ffc107;color:black}");
        out.println(".btn-del{background:#dc3545;color:white}");
        out.println(".btn-add{background:#28a745;color:white;padding:8px 16px;display:inline-block;margin-bottom:15px}");
        out.println("</style></head><body>");
        out.println("<h2>Danh sach san pham</h2>");
        out.println("<a class='btn btn-add' href='" + ctx + "/product/create'>+ Them san pham</a>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Ten</th><th>Gia (VND)</th><th>Danh muc</th><th>Thao tac</th></tr>");

        for (Product p : products) {
            out.println("<tr>");
            out.println("<td>" + p.getId() + "</td>");
            out.println("<td>" + p.getName() + "</td>");
            out.println("<td>" + (long) p.getPrice() + "</td>");
            out.println("<td>" + p.getCategory() + "</td>");
            out.println("<td>");
            out.println("<a class='btn btn-edit' href='" + ctx + "/product/edit/" + p.getId() + "'>Sua</a> ");
            out.println("<a class='btn btn-del' href='" + ctx + "/product/delete/" + p.getId() + "'>Xoa</a>");
            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table></body></html>");
    }

    private void showCreateForm(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        PrintWriter out = resp.getWriter();
        String ctx = req.getContextPath();

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Them moi</title>");
        out.println("<style>body{font-family:Arial;max-width:500px;margin:40px auto}");
        out.println("label{display:block;margin-top:12px;font-weight:bold}");
        out.println("input,select{width:100%;padding:8px;margin-top:4px;box-sizing:border-box}");
        out.println("button{margin-top:20px;padding:10px 24px;background:#007bff;color:white;border:none;border-radius:4px;cursor:pointer}");
        out.println("</style></head><body>");
        out.println("<h2>Them san pham moi</h2>");
        out.println("<form action='" + ctx + "/product/create' method='post'>");
        out.println("<label>Ten san pham:</label>");
        out.println("<input type='text' name='name' required>");
        out.println("<label>Gia (VND):</label>");
        out.println("<input type='number' name='price' min='0' required>");
        out.println("<label>Danh muc:</label>");
        out.println("<select name='category'>");
        out.println("<option value='Electronics'>Electronics</option>");
        out.println("<option value='Fashion'>Fashion</option>");
        out.println("<option value='Food'>Food</option>");
        out.println("<option value='Other'>Other</option>");
        out.println("</select>");
        out.println("<br><br><button type='submit'>Them moi</button>");
        out.println("</form>");
        out.println("<br><a href='" + ctx + "/product/index'>← Quay lai</a>");
        out.println("</body></html>");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp, String idStr)
            throws IOException {
        PrintWriter out = resp.getWriter();
        String ctx = req.getContextPath();

        int id = Integer.parseInt(idStr);
        Product found = null;
        for (Product p : products) {
            if (p.getId() == id) { found = p; break; }
        }

        if (found == null) {
            out.println("<h3>Khong tim thay san pham ID = " + id + "</h3>");
            return;
        }

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Chinh sua</title>");
        out.println("<style>body{font-family:Arial;max-width:500px;margin:40px auto}");
        out.println("label{display:block;margin-top:12px;font-weight:bold}");
        out.println("input,select{width:100%;padding:8px;margin-top:4px;box-sizing:border-box}");
        out.println("button{margin-top:20px;padding:10px 24px;background:#007bff;color:white;border:none;border-radius:4px;cursor:pointer}");
        out.println("</style></head><body>");
        out.println("<h2>Chinh sua san pham #" + id + "</h2>");
        out.println("<form action='" + ctx + "/product/edit/" + id + "' method='post'>");
        out.println("<label>Ten san pham:</label>");
        out.println("<input type='text' name='name' value='" + found.getName() + "' required>");
        out.println("<label>Gia (VND):</label>");
        out.println("<input type='number' name='price' value='" + (long) found.getPrice() + "' required>");
        out.println("<label>Danh muc:</label>");
        out.println("<select name='category'>");
        out.println("<option value='Electronics'" + ("Electronics".equals(found.getCategory()) ? " selected" : "") + ">Electronics</option>");
        out.println("<option value='Fashion'" + ("Fashion".equals(found.getCategory()) ? " selected" : "") + ">Fashion</option>");
        out.println("<option value='Food'" + ("Food".equals(found.getCategory()) ? " selected" : "") + ">Food</option>");
        out.println("<option value='Other'" + ("Other".equals(found.getCategory()) ? " selected" : "") + ">Other</option>");
        out.println("</select>");
        out.println("<br><br><button type='submit'>Cap nhat</button>");
        out.println("</form>");
        out.println("<br><a href='" + ctx + "/product/index'>← Quay lai</a>");
        out.println("</body></html>");
    }

    private void deleteProduct(HttpServletRequest req, HttpServletResponse resp, String idStr)
            throws IOException {
        int id = Integer.parseInt(idStr);
        products.removeIf(p -> p.getId() == id);
        resp.sendRedirect(req.getContextPath() + "/product/index");
    }
}