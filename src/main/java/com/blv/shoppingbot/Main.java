package com.blv.shoppingbot;

import com.blv.shoppingbot.repository.InMemoryShoppingRepository;
import com.blv.shoppingbot.repository.ShoppingRepository;
import com.blv.shoppingbot.service.ShoppingService;
import com.blv.shoppingbot.telegram.TelegramBot;
import com.blv.shoppingbot.telegram.TelegramClient;
import java.io.IOException;

public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        String token = System.getenv("TELEGRAM_BOT_TOKEN");

        if (token == null) {
            System.out.println(
                    "TELEGRAM_BOT_TOKEN is not configured"
            );
            return;
        }

        ShoppingRepository repository =
                new InMemoryShoppingRepository();

        ShoppingService shoppingService =
                new ShoppingService(repository);

        TelegramClient telegramClient =
                new TelegramClient(token);

        TelegramBot telegramBot =
                new TelegramBot(
                        telegramClient,
                        shoppingService
                );

        telegramBot.run();
    }
}
