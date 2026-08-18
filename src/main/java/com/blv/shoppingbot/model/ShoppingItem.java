package com.blv.shoppingbot.model;

import java.math.BigDecimal;

public class ShoppingItem {

    private final long id;
    private final long chatId;
    private final String name;
    private final BigDecimal price;
    private final int quantity;

    public ShoppingItem(
            long id,
            long chatId,
            String name,
            BigDecimal price,
            int quantity
    ) {
        this.id = id;
        this.chatId = chatId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public long getId() {
        return id;
    }

    public long getChatId() {
        return chatId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}