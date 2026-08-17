package com.blv.shoppingbot;

import com.blv.shoppingbot.TelegramClient;

public class Main {

    public static void main(String[] args) throws Exception {

        String token = System.getenv("TELEGRAM_BOT_TOKEN");

        if (token == null) {
            System.out.println("TELEGRAM_BOT_TOKEN is not configured");
            return;
        }

        TelegramClient telegramClient = new TelegramClient(token);

        telegramClient.getBotInfo();
    }
}
