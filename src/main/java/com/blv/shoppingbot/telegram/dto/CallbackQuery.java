package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CallbackQuery {

    private String id;
    private Message message;
    private String data;

    public String getId() {
        return id;
    }

    public Message getMessage() {
        return message;
    }

    public String getData() {
        return data;
    }
}