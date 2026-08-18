package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InlineKeyboardButton {

    private String text;

    @JsonProperty("callback_data")
    private String callbackData;

    public InlineKeyboardButton(String text, String callbackData) {
        this.text = text;
        this.callbackData = callbackData;
    }

    public String getText() {
        return text;
    }

    public String getCallbackData() {
        return callbackData;
    }
}