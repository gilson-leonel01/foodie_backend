/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.shoppingCartServlets;

import www.unoplus.com.foodie_backend.utils.DatabaseUtil;
import www.unoplus.com.foodie_backend.controllers.ShoppingCartController;
import www.unoplus.com.foodie_backend.controllers.OrderController;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/CheckoutServlet"})
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String shippingAddress = request.getParameter("shipping_address");
        int customerId = Integer.parseInt(request.getParameter("customer_id"));

        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            ShoppingCartController cartController = new ShoppingCartController(connection);
            OrderController orderController = new OrderController(connection);
            boolean success = true;
            //boolean success = orderController.insertOrder(customerId, shippingAddress);
            if (success) {
                //cartController.clearCart();
                response.sendRedirect("orderConfirmation.jsp");
            } else {
                request.setAttribute("message", "Error to finishing the order.");
                request.getRequestDispatcher("viewCart.jsp").forward(request, response);
            }
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}