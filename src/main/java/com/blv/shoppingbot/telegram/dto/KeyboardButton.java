package com.blv.shoppingbot.telegram.dto;

public class KeyboardButton {

    private String text;

    public KeyboardButton(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}