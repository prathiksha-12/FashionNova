package com.fashionstore.dao;

import com.fashionstore.model.CartItem;
import java.util.List;

public interface CartItemDao {

    int addCartItem(CartItem item);

    int updateCartItem(CartItem item);

    int removeCartItem(int itemId);

    List<CartItem> getItemsByCartId(int cartId);
}