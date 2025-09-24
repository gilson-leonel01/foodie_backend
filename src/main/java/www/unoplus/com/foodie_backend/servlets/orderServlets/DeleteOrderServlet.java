/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.orderServlets;

import www.unoplus.com.foodie_backend.utils.DatabaseUtil;
import www.unoplus.com.foodie_backend.controllers.OrderController;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "DeleteOrderServlet", urlPatterns = {"/DeleteOrderServlet"})
public class DeleteOrderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("order_id"));

        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            OrderController orderController = new OrderController(connection);
            if (orderController.deleteOrder(orderId)) {
                response.sendRedirect("ListOrdersServlet");
            } else {
                request.setAttribute("message", "Error deleting order.");
                request.getRequestDispatcher("ListOrdersServlet").forward(request, response);
            }
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}