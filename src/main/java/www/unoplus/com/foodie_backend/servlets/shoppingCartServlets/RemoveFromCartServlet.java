/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.shoppingCartServlets;

import www.unoplus.com.foodie_backend.utils.DatabaseUtil;
import www.unoplus.com.foodie_backend.controllers.ShoppingCartController;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RemoveFromCartServlet", urlPatterns = {"/RemoveFromCartServlet"})
public class RemoveFromCartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int itemId = Integer.parseInt(request.getParameter("item_id"));

        Connection connection = DatabaseUtil.getConnection();
        if (connection != null) {
            ShoppingCartController cartController = new ShoppingCartController(connection);
            if (cartController.deleteItemFromCart(itemId)) {
                response.sendRedirect("ViewCartServlet");
            } else {
                request.setAttribute("message", "Error removing into cart.");
                request.getRequestDispatcher("ViewCartServlet").forward(request, response);
            }
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }
}