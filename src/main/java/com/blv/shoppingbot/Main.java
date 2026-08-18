package com.blv.shoppingbot;

import com.blv.shoppingbot.repository.InMemoryShoppingRepository;
import com.blv.shoppingbot.repository.ShoppingRepository;
import com.blv.shoppingbot.service.ShoppingService;
import com.blv.shoppingbot.telegram.TelegramBot;
import com.blv.shoppingbot.telegram.TelegramClient;
import java.io.IOException;
import com.blv.shoppingbot.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import com.blv.shoppingbot.repository.JdbcShoppingRepository;


public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException, SQLException {

        String token = System.getenv("TELEGRAM_BOT_TOKEN");

        if (token == null) {
            System.out.println(
                    "TELEGRAM_BOT_TOKEN is not configured"
            );
            return;
        }

        DatabaseConnection databaseConnection =
                new DatabaseConnection();

        ShoppingRepository repository =
                new JdbcShoppingRepository(databaseConnection);

        ShoppingService shoppingService =
                new ShoppingService(repository);

        TelegramClient telegramClient =
                new TelegramClient(token);

        TelegramBot telegramBot =
                new TelegramBot(
                        telegramClient,
                        shoppingService
                );

        try (Connection connection = databaseConnection.getConnection()) {
            System.out.println("MySQL connection: OK");
        }


        telegramBot.run();
    }
}
