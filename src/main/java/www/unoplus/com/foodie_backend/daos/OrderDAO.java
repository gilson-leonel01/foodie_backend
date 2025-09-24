/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.daos;

import www.unoplus.com.foodie_backend.models.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gilso
 */

public class OrderDAO {
    private final Connection connection;

    public OrderDAO(Connection connection) {
        this.connection = connection;
    }

    public boolean insertOrder(Order order) {
        String sql = "INSERT INTO Orderr (customer_id, total, delivery_price, discount, description) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, order.getCustomerId());
            stmt.setDouble(2, order.getTotal());
            stmt.setDouble(3, order.getDeliveryPrice());
            stmt.setDouble(4, order.getDiscount());
            stmt.setString(5, order.getDescription());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error inserting order: " + e.getMessage());
            return false;
        }
    }
    public boolean updateOrder(Order order) {
        String sql = "UPDATE Orderr SET customer_id = ?, total = ?, delivery_price = ?, discount = ?, description = ? WHERE order_id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, order.getOrderId());
            stmt.setDouble(2, order.getTotal());
            stmt.setDouble(3, order.getDeliveryPrice());
            stmt.setDouble(4, order.getDiscount());
            stmt.setString(5, order.getDescription());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating order: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteOrder(int id) {
        String sql = "DELETE FROM Orderr WHERE order_id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting order: " + e.getMessage());
            return false;
        }
    }
    
    public List<Order> listOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM Orderr";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
                
            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setTotal(rs.getDouble("total"));
                order.setDeliveryPrice(rs.getDouble("delivery_price"));
                order.setDiscount(rs.getDouble("discount"));
                order.setDescription(rs.getString("description"));
                orders.add(order);
            }
        } catch (SQLException e) {
            System.out.println("Error listing orders: " + e.getMessage());
        }
        
        return orders;
    }

    public Order searchOrderById(int id) {
        String sql = "SELECT * FROM Orderr WHERE order_id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Order order = new Order();
                    order.setOrderId(rs.getInt("order_id"));
                    order.setCustomerId(rs.getInt("customer_id"));
                    order.setTotal(rs.getDouble("total"));
                    order.setDeliveryPrice(rs.getDouble("delivery_price"));
                    order.setDiscount(rs.getDouble("discount"));
                    order.setDescription(rs.getString("description"));
                    return order;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching for order by ID: " + e.getMessage());
        }
        
        return null; 
    }
    
    public boolean orderExists(int id) {
        String sql = "SELECT * FROM Orderr WHERE order_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 
        } catch (SQLException e) {
            System.out.println("Error checking if order exists: " + e.getMessage());
            return false;
        }
    }
}