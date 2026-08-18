package com.blv.shoppingbot.service;

import com.blv.shoppingbot.model.ShoppingItem;
import com.blv.shoppingbot.repository.InMemoryShoppingRepository;
import com.blv.shoppingbot.repository.ShoppingRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ShoppingServiceTest {

    @Test
    void shouldAddShoppingItem() {

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService service =
                new ShoppingService(repository);

        ShoppingItem item =
                service.addItem(
                        100L,
                        "Молоко",
                        "120"
                );

        assertEquals("Молоко", item.getName());
        assertEquals(
                new BigDecimal("120"),
                item.getPrice()
        );
    }

    @Test
    void shouldCalculateTotalPrice() {

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService service =
                new ShoppingService(repository);

        service.addItem(100L, "Молоко", "120");
        service.addItem(100L, "Хлеб", "80");
        service.addItem(100L, "Кофе", "450");

        BigDecimal total =
                service.getTotal(100L);

        assertEquals(
                new BigDecimal("650"),
                total
        );
    }

    @Test
    void shouldDeleteShoppingItem() {

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService service =
                new ShoppingService(repository);

        ShoppingItem item =
                service.addItem(
                        100L,
                        "Молоко",
                        "120"
                );

        boolean deleted =
                service.deleteItem(
                        100L,
                        item.getId()
                );

        assertEquals(true, deleted);
        assertEquals(
                0,
                service.getItems(100L).size()
        );
    }

    @Test
    void shouldRejectNegativePrice() {

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService service =
                new ShoppingService(repository);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addItem(
                        100L,
                        "Молоко",
                        "-120"
                )
        );
    }

    @Test
    void shouldReturnItemsOnlyForSpecifiedChat() {

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService service =
                new ShoppingService(repository);

        service.addItem(100L, "Молоко", "120");
        service.addItem(200L, "Кофе", "450");

        List<ShoppingItem> items =
                service.getItems(100L);

        assertEquals(1, items.size());
        assertEquals("Молоко", items.get(0).getName());
    }
}