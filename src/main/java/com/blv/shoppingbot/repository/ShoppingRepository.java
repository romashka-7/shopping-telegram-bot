package com.blv.shoppingbot.repository;

import com.blv.shoppingbot.model.ShoppingItem;

import java.math.BigDecimal;
import java.util.List;

public interface ShoppingRepository {

    ShoppingItem save(long chatId, String name, BigDecimal price);

    List<ShoppingItem> findAllByChatId(long chatId);

    boolean deleteById(long chatId, long id);

    void deleteAllByChatId(long chatId);

    boolean updateQuantity(long chatId, long id, int quantity);

}
