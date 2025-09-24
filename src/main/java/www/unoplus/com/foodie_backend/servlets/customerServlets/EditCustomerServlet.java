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

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author gilso
 */

@WebServlet(name = "EditCustomerServlet", urlPatterns = {"/EditCustomerServlet"})
public class EditCustomerServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String customerId = request.getParameter("cutomer_id");
        
        Connection connection = DatabaseUtil.getConnection();
        
        if (connection != null) {
            CustomerController CustomerController = new CustomerController(connection);
            Customer customer = CustomerController.searchCustomerById(Integer.parseInt(customerId));
            
            if (customer != null) {
                request.setAttribute("customer", customer);
                request.getRequestDispatcher("editCustomer.jsp").forward(request, response);
            } else {
                request.setAttribute("message", "Customer not found.");
                request.getRequestDispatcher("listCustomers.jsp").forward(request, response);
            }
            
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String customerId = request.getParameter("customer_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phone_number");
        String address = request.getParameter("address");
        String aptNumber = request.getParameter("apt_number");
        String postalCode = request.getParameter("postal_code");
        
        Connection connection = DatabaseUtil.getConnection();
        
        if (connection != null) {
            CustomerController customerController = new CustomerController(connection);
            Customer customer = new Customer();
            
            customer.setCustomerId(Integer.parseInt(customerId));
            customer.setFirstName(firstName);
            customer.setLastName(lastName);
            customer.setEmail(email);
            customer.setPhoneNumber(phoneNumber);
            customer.setAddress(address);
            customer.setAptNumber(aptNumber);
            customer.setPostalCode(postalCode);
            
            if (customerController.updateCustomer(customer)) {
                response.sendRedirect("listCustomers.jsp");
            } else {
                request.setAttribute("message", "Error updating customer.");
                request.setAttribute("customer", customer);
                request.getRequestDispatcher("editCustomer.jsp").forward(request, response);
            }
            
            DatabaseUtil.closeConnection(connection);
        } else {
            System.out.println("Failed to connect to database");
        }
    }
}