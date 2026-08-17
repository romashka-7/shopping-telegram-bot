package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Message {

    @JsonProperty("message_id")
    private long messageId;

    private Chat chat;

    private String text;

    public Message() {
    }

    public long getMessageId() {
        return messageId;
    }

    public Chat getChat() {
        return chat;
    }

    public String getText() {
        return text;
    }
}