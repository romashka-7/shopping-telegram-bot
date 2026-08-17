package com.blv.shoppingbot;

import com.blv.shoppingbot.telegram.TelegramClient;
import com.blv.shoppingbot.telegram.TelegramBot;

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

        TelegramClient telegramClient =
                new TelegramClient(token);

        TelegramBot telegramBot =
                new TelegramBot(telegramClient);

        telegramBot.run();
    }
}
