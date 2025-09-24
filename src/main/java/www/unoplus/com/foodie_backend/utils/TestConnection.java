/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package www.unoplus.com.foodie_backend.utils;

import java.sql.Connection;

/**
 *
 * @author gilso
 */

public class TestConnection {
    
    public static void main(String[] args) {
        Connection connection = DatabaseUtil.getConnection();
        
        if (connection != null) {
            System.out.println("Connection established successfully!");
        } else {
            System.out.println("Failed to establish connection.");
        }
        
        DatabaseUtil.closeConnection(connection);
    }
}

