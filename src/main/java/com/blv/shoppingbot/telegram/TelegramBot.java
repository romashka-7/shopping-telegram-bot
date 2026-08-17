package com.blv.shoppingbot.telegram;

import com.blv.shoppingbot.telegram.dto.GetUpdatesResponse;
import com.blv.shoppingbot.telegram.dto.Message;
import com.blv.shoppingbot.telegram.dto.Update;

import java.io.IOException;

public class TelegramBot {

    private final TelegramClient telegramClient;

    public TelegramBot(TelegramClient telegramClient) {
        this.telegramClient = telegramClient;
    }

    public void run() {

        long offset = 0;

        while (true) {

            try {
                GetUpdatesResponse response =
                        telegramClient.getUpdates(offset);

                for (Update update : response.getResult()) {

                    offset = update.getUpdateId() + 1;

                    Message message = update.getMessage();

                    if (message != null && message.getText() != null) {

                        String text = message.getText();
                        long chatId = message.getChat().getId();

                        System.out.println("Message: " + text);

                        switch (text) {

                            case "/start" ->
                                    telegramClient.sendMessage(
                                            chatId,
                                            "Привет! Я Shopping Tracker Bot."
                                    );

                            case "/help" ->
                                    telegramClient.sendMessage(
                                            chatId,
                                            """
                                            Доступные команды:
                                            /start - запуск бота
                                            /help - помощь
                                            """
                                    );
                        }
                    }
                }

            } catch (IOException e) {

                System.out.println(
                        "Telegram connection error: " + e.getMessage()
                );

                try {
                    Thread.sleep(3000);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    return;
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}