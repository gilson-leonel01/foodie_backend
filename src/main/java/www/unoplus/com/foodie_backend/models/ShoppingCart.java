/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package www.unoplus.com.foodie_backend.models;


/**
 *
 * @author gilso
 */

public class ShoppingCart {
    private int cartId;
    private int orderId;
    private double productPrice;
    private int productQuantity;

    public ShoppingCart(int cartId, int orderId, double productPrice, int productQuantity) {
        this.cartId = cartId;
        this.orderId = orderId;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;
    }

    public ShoppingCart() {
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }
}