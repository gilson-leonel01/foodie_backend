/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.servlets.customerServlets;

import www.unoplus.com.foodie_backend.models.Customer;
import www.unoplus.com.foodie_backend.controllers.CustomerController;
import www.unoplus.com.foodie_backend.utils.DatabaseUtil;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author gilso
 */

@WebServlet(name = "ListCustomersServlet", urlPatterns = {"/ListCustomersServlet"})
public class ListCustomersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection connection = DatabaseUtil.getConnection();
        
        if (connection != null) {
            CustomerController customerController = new CustomerController(connection);
            List<Customer> customers = customerController.listCustomers();
            
            if (customers != null) {
                request.setAttribute("customers", customers);
                request.getRequestDispatcher("listCustomers.jsp").forward(request, response);
            } else {
                request.setAttribute("message", "Error listing customers.");
                request.getRequestDispatcher("listCustomers.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("message", "Failed to connect to database.");
            request.getRequestDispatcher("listCustomers.jsp").forward(request, response);
        }
    }
}