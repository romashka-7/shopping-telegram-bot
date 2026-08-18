package com.blv.shoppingbot.telegram;

import com.blv.shoppingbot.telegram.dto.GetUpdatesResponse;
import com.blv.shoppingbot.telegram.dto.Message;
import com.blv.shoppingbot.telegram.dto.Update;
import com.blv.shoppingbot.model.ShoppingItem;
import com.blv.shoppingbot.service.ShoppingService;

import com.blv.shoppingbot.telegram.dto.KeyboardButton;
import com.blv.shoppingbot.telegram.dto.ReplyKeyboardMarkup;
import com.blv.shoppingbot.telegram.state.UserState;

import com.blv.shoppingbot.telegram.dto.InlineKeyboardButton;
import com.blv.shoppingbot.telegram.dto.InlineKeyboardMarkup;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import java.io.IOException;

public class TelegramBot {

    private final TelegramClient telegramClient;
    private final ShoppingService shoppingService;
    private final Map<Long, UserState> userStates = new HashMap<>();
    public TelegramBot(
            TelegramClient telegramClient,
            ShoppingService shoppingService
    ) {
        this.telegramClient = telegramClient;
        this.shoppingService = shoppingService;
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

                        handleMessage(chatId, text);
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


    private void handleMessage(long chatId, String text)
            throws IOException, InterruptedException {

        UserState state =
                userStates.getOrDefault(chatId, UserState.IDLE);

        if (state == UserState.WAITING_FOR_ITEM) {
            addItemFromInput(chatId, text);
            return;
        }

        if (text.equals("/start")) {

            telegramClient.sendMessage(
                    chatId,
                    "Добро пожаловать в Shopping Tracker Bot!",
                    createMainKeyboard()
            );

        } else if (text.equals("/help") || text.equals("❓ Помощь")) {

            telegramClient.sendMessage(
                    chatId,
                    """
                    Команды:
                    /add название цена
                    /list
                    /delete id
                    """
            );

        } else if (text.equals("➕ Добавить")) {

            userStates.put(chatId, UserState.WAITING_FOR_ITEM);

            telegramClient.sendMessage(
                    chatId,
                    "Введите название и цену товара.\nНапример: Молоко 120"
            );

        } else if (text.startsWith("/add ")) {

            addItem(chatId, text);

        } else if (text.equals("/list") || text.equals("📋 Список")) {

            showList(chatId);

        } else if (text.startsWith("/delete ")) {

            deleteItem(chatId, text);

        } else if (text.equals("🗑 Удалить")) {

            showDeleteMenu(chatId);

        } else {

            telegramClient.sendMessage(
                    chatId,
                    "Неизвестная команда. Используй /help"
            );
        }
    }

    private void addItem(long chatId, String text)
            throws IOException, InterruptedException {

        String value = text.substring(5).trim();

        int lastSpace = value.lastIndexOf(" ");

        if (lastSpace == -1) {
            telegramClient.sendMessage(
                    chatId,
                    "Формат: /add название цена"
            );
            return;
        }

        String name =
                value.substring(0, lastSpace).trim();

        String price =
                value.substring(lastSpace + 1).trim();

        try {

            ShoppingItem item =
                    shoppingService.addItem(
                            chatId,
                            name,
                            price
                    );

            telegramClient.sendMessage(
                    chatId,
                    "Добавлено: "
                            + item.getName()
                            + " — "
                            + item.getPrice()
                            + " ₽"
            );

        } catch (NumberFormatException e) {

            telegramClient.sendMessage(
                    chatId,
                    "Цена должна быть числом."
            );
        }
    }


    private void addItemFromInput(long chatId, String text)
            throws IOException, InterruptedException {

        int lastSpace = text.lastIndexOf(" ");

        if (lastSpace == -1) {
            telegramClient.sendMessage(
                    chatId,
                    "Введите так: Молоко 120"
            );
            return;
        }

        String name = text.substring(0, lastSpace).trim();
        String price = text.substring(lastSpace + 1).trim();

        try {
            ShoppingItem item =
                    shoppingService.addItem(chatId, name, price);

            userStates.put(chatId, UserState.IDLE);

            telegramClient.sendMessage(
                    chatId,
                    "Добавлено: " + item.getName()
                            + " — " + item.getPrice() + " ₽"
            );

        } catch (NumberFormatException e) {
            telegramClient.sendMessage(
                    chatId,
                    "Цена должна быть числом"
            );
        }
    }



    private void showList(long chatId)
            throws IOException, InterruptedException {

        List<ShoppingItem> items =
                shoppingService.getItems(chatId);

        if (items.isEmpty()) {

            telegramClient.sendMessage(
                    chatId,
                    "Список покупок пуст."
            );

            return;
        }

        StringBuilder result =
                new StringBuilder("Список покупок:\n\n");

        for (ShoppingItem item : items) {

            result.append(item.getId())
                    .append(". ")
                    .append(item.getName())
                    .append(" — ")
                    .append(item.getPrice())
                    .append(" ₽\n");
        }

        result.append("\nИтого: ")
                .append(shoppingService.getTotal(chatId))
                .append(" ₽");

        telegramClient.sendMessage(
                chatId,
                result.toString()
        );
    }


    private void deleteItem(long chatId, String text)
            throws IOException, InterruptedException {

        String value =
                text.substring("/delete".length()).trim();

        try {

            long id = Long.parseLong(value);

            boolean deleted =
                    shoppingService.deleteItem(chatId, id);

            if (deleted) {

                telegramClient.sendMessage(
                        chatId,
                        "Покупка удалена."
                );

            } else {

                telegramClient.sendMessage(
                        chatId,
                        "Покупка с таким id не найдена."
                );
            }

        } catch (NumberFormatException e) {

            telegramClient.sendMessage(
                    chatId,
                    "Формат: /delete id"
            );
        }
    }

    private ReplyKeyboardMarkup createMainKeyboard() {
        return new ReplyKeyboardMarkup(
                List.of(
                        List.of(
                                new KeyboardButton("➕ Добавить"),
                                new KeyboardButton("📋 Список")
                        ),
                        List.of(
                                new KeyboardButton("🗑 Удалить"),
                                new KeyboardButton("🧹 Очистить всё")
                        ),
                        List.of(
                                new KeyboardButton("❓ Помощь")
                        )
                ),
                true
        );
    }


    private void showDeleteMenu(long chatId)
            throws IOException, InterruptedException {

        List<ShoppingItem> items =
                shoppingService.getItems(chatId);

        if (items.isEmpty()) {
            telegramClient.sendMessage(
                    chatId,
                    "Список покупок пуст."
            );
            return;
        }

        List<List<InlineKeyboardButton>> buttons =
                items.stream()
                        .map(item -> List.of(
                                new InlineKeyboardButton(
                                        item.getName() + " — " + item.getPrice() + " ₽",
                                        "item:" + item.getId()
                                )
                        ))
                        .toList();

        InlineKeyboardMarkup keyboard =
                new InlineKeyboardMarkup(buttons);

        telegramClient.sendMessage(
                chatId,
                "Выберите товар:",
                keyboard
        );
    }
}