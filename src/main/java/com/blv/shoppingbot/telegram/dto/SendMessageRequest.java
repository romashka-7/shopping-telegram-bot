package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SendMessageRequest {

    @JsonProperty("chat_id")
    private final long chatId;

    private final String text;

    public SendMessageRequest(long chatId, String text) {
        this.chatId = chatId;
        this.text = text;
    }

    public long getChatId() {
        return chatId;
    }

    public String getText() {
        return text;
    }
}