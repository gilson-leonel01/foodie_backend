/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.controllers;

import www.unoplus.com.foodie_backend.models.ShoppingCart;
import www.unoplus.com.foodie_backend.daos.ShoppingCartDAO;

import java.sql.Connection;
import java.util.List;

/**
 *
 * @author gilso
 */

public class ShoppingCartController extends ShoppingCartDAO {

    public ShoppingCartController(Connection connection) {
        super(connection);
    }

    public boolean addItemToCart(ShoppingCart cartItem) {
        if (!orderExistsInCart(cartItem.getOrderId())) {
            return false;
        }
        
        return super.insertItemIntoCart(cartItem);
    }

    @Override
    public List<ShoppingCart> listItemsCart(int orderId) {
        return super.listItemsCart(orderId);
    }

    @Override
    public boolean deleteItemFromCart(int cartId) {
        if (!cartExists(cartId)) {
            return false;
        }
        return super.deleteItemFromCart(cartId);
    }

    @Override
    public ShoppingCart searchCartById(int id) {
        return super.searchCartById(id);
    }

    public boolean cartAlreadyExists(int id) {
        return super.cartExists(id);
    }
}