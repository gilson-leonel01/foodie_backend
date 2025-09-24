/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.controllers;

import www.unoplus.com.foodie_backend.models.Order;
import www.unoplus.com.foodie_backend.daos.OrderDAO;

import java.sql.Connection;
import java.util.List;

/**
 *
 * @author gilso
 */

public class OrderController extends OrderDAO {

    public OrderController(Connection connection) {
        super(connection);
    }

    public boolean registerOrder(Order order) {
        if(orderAlreadyExists(order.getOrderId())) { 
           return false; 
        }
       return super.insertOrder(order);
    }

    @Override
    public boolean updateOrder(Order order) { 
        if(!orderAlreadyExists(order.getOrderId())) { 
           return false; 
        }
        return super.updateOrder(order); 
    }

    @Override
    public boolean deleteOrder(int id) { 
        if(!orderAlreadyExists(id)) { 
           return false; 
        } 
        return super.deleteOrder(id); 
    }
    
    public boolean orderAlreadyExists(int id) { 
       return super.orderExists(id); 
    }

    @Override
    public List<Order> listOrders() { 
       return super.listOrders(); 
    }

    @Override
    public Order searchOrderById(int id) { 
       return super.searchOrderById(id); 
    }
}