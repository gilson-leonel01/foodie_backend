/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.customerServlets;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import www.unoplus.com.foodie_backend.controllers.CustomerController;
import www.unoplus.com.foodie_backend.utils.DatabaseUtil;

/**
 *
 * @author gilso
 */

@WebServlet(name = "DeleteCustomerServlet", urlPatterns = {"/DeleteCustomerServlet"})
public class DeleteCustomerServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int customerId = Integer.parseInt(request.getParameter("customer_id"));
        
        Connection connection = DatabaseUtil.getConnection();
        
        if (connection != null) {
            CustomerController customerController = new CustomerController(connection);
            if (customerController.deleteCustomer(customerId)) {
                response.sendRedirect("ListCustomersServlet");
            } else {
                request.setAttribute("message", "Error deleting customer.");
                request.getRequestDispatcher("ListCustomersServlet").forward(request, response);
            }
        } else {
            request.setAttribute("message", "Failed to connect to database.");
            request.getRequestDispatcher("ListCustomersServlet").forward(request, response);
        }
    }
}