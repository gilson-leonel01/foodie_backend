/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.shoppingCartServlets;

import www.unoplus.com.foodie_backend.utils.DatabaseUtil;
import www.unoplus.com.foodie_backend.controllers.ShoppingCartController;
import www.unoplus.com.foodie_backend.models.ShoppingCart;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "UpdateCartServlet", urlPatterns = {"/UpdateCartServlet"})
public class UpdateCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int itemId = Integer.parseInt(request.getParameter("item_id"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            ShoppingCartController cartController = new ShoppingCartController(connection);
            ShoppingCart item = cartController.searchCartById(itemId);
            if (item != null) {
                item.setProductQuantity(quantity);
                if (cartController.addItemToCart(item)) {
                    response.sendRedirect("ViewCartServlet");
                } else {
                    request.setAttribute("message", "Error updating cart.");
                    request.getRequestDispatcher("ViewCartServlet").forward(request, response);
                }
            } else {
                request.setAttribute("message", "Item not found in cart.");
                request.getRequestDispatcher("ViewCartServlet").forward(request, response);
            }
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}