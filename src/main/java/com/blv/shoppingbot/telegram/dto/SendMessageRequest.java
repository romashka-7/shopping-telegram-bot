package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;
public class SendMessageRequest {

    @JsonProperty("chat_id")
    private final long chatId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("reply_markup")
    private ReplyKeyboardMarkup replyMarkup;

    private final String text;

    public SendMessageRequest(long chatId, String text) {
        this.chatId = chatId;
        this.text = text;
    }

    public SendMessageRequest(
            long chatId,
            String text,
            ReplyKeyboardMarkup replyMarkup
    ) {
        this.chatId = chatId;
        this.text = text;
        this.replyMarkup = replyMarkup;
    }

    public long getChatId() {
        return chatId;
    }

    public String getText() {
        return text;
    }

    public ReplyKeyboardMarkup getReplyMarkup() {
        return replyMarkup;
    }
}