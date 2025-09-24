/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.controllers;

import www.unoplus.com.foodie_backend.models.Customer;
import www.unoplus.com.foodie_backend.daos.CustomerDAO;

import java.sql.Connection;
import java.util.List;

/**
 *
 * @author gilso
 */

public class CustomerController extends CustomerDAO {

   public CustomerController(Connection connection) {
      super(connection);
   }

   public boolean registerCustomer(Customer customer) {
      if(emailAlreadyExists(customer.getEmail())) { 
         return false; 
      }
      return super.insertCustomer(customer);
   }

    @Override
    public boolean updateCustomer(Customer customer) { 
         if(!customerAlreadyExists(customer.getCustomerId())) { 
           return false; 
         }
        return super.updateCustomer(customer); 
    }

    @Override
    public boolean deleteCustomer(int id) { 
        if(!customerAlreadyExists(id)) { 
           return false; 
        } 
        return super.deleteCustomer(id); 
    }

    public boolean emailAlreadyExists(String email) { 
       return super.emailExists(email); 
    }
    
    public boolean customerAlreadyExists(int id) { 
       return super.customerExists(id); 
    }

    @Override
    public List<Customer> listCustomers() { 
       return super.listCustomers(); 
    }

    @Override
    public Customer searchCustomerById(int id) { 
       return super.searchCustomerById(id); 
    }
}