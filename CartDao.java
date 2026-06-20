package com.fashionstore.dao;

import com.fashionstore.model.Cart;

public interface CartDao {

    Cart getCartByUserId(int userId);

    int createCart(int userId);

    int clearCart(int cartId);
}