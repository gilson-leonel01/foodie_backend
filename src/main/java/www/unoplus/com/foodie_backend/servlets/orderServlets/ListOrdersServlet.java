/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.orderServlets;

import www.unoplus.com.foodie_backend.utils.DatabaseUtil;
import www.unoplus.com.foodie_backend.controllers.OrderController;
import www.unoplus.com.foodie_backend.models.Order;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ListOrdersServlet", urlPatterns = {"/ListOrdersServlet"})
public class ListOrdersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            OrderController orderController = new OrderController(connection);
            List<Order> orders = orderController.listOrders();
            request.setAttribute("orders", orders);
            request.getRequestDispatcher("listOrders.jsp").forward(request, response);
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}