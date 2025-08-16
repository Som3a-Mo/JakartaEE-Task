package org.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private static final List<Product> products = new ArrayList<>();
    private static int idCounter = 1;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        out.println("[");
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            out.printf("{\"id\":%d, \"name\":\"%s\", \"price\":%.2f}", p.getId(), p.getName(), p.getPrice());
            if (i < products.size() - 1) out.println(",");
        }
        out.println("]");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        Product p = new Product(idCounter++, name, price);
        products.add(p);
        resp.getWriter().println("Product added: " + p.getName());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                products.add(new Product(id, name, price));
                break;
            }
        }
        resp.getWriter().println("Product updated (id=" + id + ")");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        products.removeIf(p -> p.getId() == id);

        resp.getWriter().println("Product deleted (id=" + id + ")");
    }
}
