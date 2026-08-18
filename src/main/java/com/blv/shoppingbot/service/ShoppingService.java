package com.blv.shoppingbot.service;

import com.blv.shoppingbot.model.ShoppingItem;
import com.blv.shoppingbot.repository.ShoppingRepository;

import com.blv.shoppingbot.repository.ShoppingRepository;

import java.math.BigDecimal;
import java.util.List;

public class ShoppingService {

    private final ShoppingRepository repository;

    public ShoppingService(ShoppingRepository repository) {
        this.repository = repository;
    }

    public ShoppingItem addItem(
            long chatId,
            String name,
            String priceText
    ) {

        BigDecimal price =
                new BigDecimal(priceText.replace(",", "."));

        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Цена не может быть отрицательной"
            );
        }

        return repository.save(chatId, name, price);
    }

    public List<ShoppingItem> getItems(long chatId) {
        return repository.findAllByChatId(chatId);
    }

    public boolean deleteItem(long chatId, long id) {
        return repository.deleteById(chatId, id);
    }

    public BigDecimal getTotal(long chatId) {

        return getItems(chatId)
                .stream()
                .map(item ->
                        item.getPrice()
                                .multiply(BigDecimal.valueOf(item.getQuantity()))
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    public void clearItems(long chatId) {
        repository.deleteAllByChatId(chatId);
    }

    public boolean updateQuantity(long chatId, long id, int quantity) {

        if (quantity < 1) {
            return false;
        }

        return repository.updateQuantity(chatId, id, quantity);
    }
}