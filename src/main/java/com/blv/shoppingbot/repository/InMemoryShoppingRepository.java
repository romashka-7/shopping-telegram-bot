package com.blv.shoppingbot.repository;

import com.blv.shoppingbot.model.ShoppingItem;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryShoppingRepository implements ShoppingRepository {

    private final Map<Long, ShoppingItem> items = new LinkedHashMap<>();

    private long nextId = 1;

    @Override
    public ShoppingItem save(long chatId, String name, BigDecimal price) {

        ShoppingItem item =
                new ShoppingItem(nextId++, chatId, name, price);

        items.put(item.getId(), item);

        return item;
    }

    @Override
    public List<ShoppingItem> findAllByChatId(long chatId) {

        return items.values()
                .stream()
                .filter(item -> item.getChatId() == chatId)
                .toList();
    }

    @Override
    public boolean deleteById(long chatId, long id) {

        ShoppingItem item = items.get(id);

        if (item == null || item.getChatId() != chatId) {
            return false;
        }

        items.remove(id);
        return true;
    }
}