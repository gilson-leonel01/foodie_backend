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

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "UpdateOrderServlet", urlPatterns = {"/UpdateOrderServlet"})
public class UpdateOrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("order_id"));
        int customerId = Integer.parseInt(request.getParameter("customer_id"));

        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            OrderController orderController = new OrderController(connection);
            Order order = orderController.searchOrderById(orderId);
            if (order != null) {
                order.setCustomerId(customerId);
                if (orderController.updateOrder(order)) {
                    response.sendRedirect("listOrders.jsp");
                } else {
                    request.setAttribute("message", "Error updating order.");
                    request.setAttribute("order", order);
                    request.getRequestDispatcher("editOrder.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("message", "Order not found.");
                request.getRequestDispatcher("listOrders.jsp").forward(request, response);
            }
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}