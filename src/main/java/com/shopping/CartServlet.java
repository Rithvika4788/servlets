package com.shopping;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String product = request.getParameter("product");
        double price = Double.parseDouble(request.getParameter("price"));

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO cart(username,product_name,price) VALUES(?,?,?)");

            ps.setString(1, username);
            ps.setString(2, product);
            ps.setDouble(3, price);

            ps.executeUpdate();

            response.getWriter().println("Product Added To Cart");

            con.close();

        } catch(Exception e) {

            e.printStackTrace();

        }
    }
}