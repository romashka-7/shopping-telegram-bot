package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ReplyKeyboardMarkup {

    private List<List<KeyboardButton>> keyboard;

    @JsonProperty("resize_keyboard")
    private boolean resizeKeyboard;

    public ReplyKeyboardMarkup(
            List<List<KeyboardButton>> keyboard,
            boolean resizeKeyboard
    ) {
        this.keyboard = keyboard;
        this.resizeKeyboard = resizeKeyboard;
    }

    public List<List<KeyboardButton>> getKeyboard() {
        return keyboard;
    }

    public boolean isResizeKeyboard() {
        return resizeKeyboard;
    }
}