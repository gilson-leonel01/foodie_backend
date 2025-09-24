/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.daos;

import www.unoplus.com.foodie_backend.models.ShoppingCart;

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

public class ShoppingCartDAO {
    private final Connection connection;

    public ShoppingCartDAO(Connection connection) {
        this.connection = connection;
    }

    public boolean insertItemIntoCart(ShoppingCart cartItem) {
        String sql = "INSERT INTO ShoppingCart (order_id, product_price, product_quantity) VALUES (?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, cartItem.getOrderId());
            stmt.setDouble(2, cartItem.getProductPrice());
            stmt.setInt(3, cartItem.getProductQuantity());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding item to cart: " + e.getMessage());
            return false;
        }
    }

    public List<ShoppingCart> listItemsCart(int orderId) {
        List<ShoppingCart> cartItems = new ArrayList<>();
        String sql = "SELECT * FROM ShoppingCart WHERE order_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, orderId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ShoppingCart cartItem = new ShoppingCart();
                cartItem.setCartId(rs.getInt("cart_id"));
                cartItem.setOrderId(orderId);
                cartItem.setProductPrice(rs.getDouble("product_price"));
                cartItem.setProductQuantity(rs.getInt("product_quantity"));
                cartItems.add(cartItem);
            }
        } catch (SQLException e) {
            System.out.println("Error listing cart items: " + e.getMessage());
        }
        return cartItems; 
    }

    public boolean deleteItemFromCart(int cartId) { 
        String sql = "DELETE FROM ShoppingCart WHERE cart_id = ?"; 

        try (PreparedStatement stmt = connection.prepareStatement(sql)) { 
            stmt.setInt(1, cartId); 
            stmt.executeUpdate(); 
            return true; 
        } catch (SQLException e) { 
            System.out.println("Error deleting item from cart: " + e.getMessage()); 
            return false; 
        } 
    }
    
    public ShoppingCart searchCartById(int id) {
        String sql = "SELECT * FROM ShoppingCart WHERE cart_id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    ShoppingCart cart = new ShoppingCart();
                    cart.setCartId(rs.getInt("cart_id"));
                    cart.setOrderId(rs.getInt("order_id"));
                    cart.setProductPrice(rs.getDouble("product_price"));
                    cart.setProductQuantity(rs.getInt("product_quantity"));
                    
                    return cart;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching for cart by ID: " + e.getMessage());
        }
        
        return null; 
    }
    
    public boolean orderExistsInCart(int orderId) {
        String sql = "SELECT * FROM ShoppingCart WHERE order_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, orderId);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 
        } catch (SQLException e) {
            System.out.println("Error checking if order exists in cart: " + e.getMessage());
            return false;
        }
    }
    
    public boolean cartExists(int cartId) {
        String sql = "SELECT * FROM ShoppingCart WHERE cart_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, cartId);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); 
        } catch (SQLException e) {
            System.out.println("Error checking if cart exists: " + e.getMessage());
            return false;
        }
    }
}