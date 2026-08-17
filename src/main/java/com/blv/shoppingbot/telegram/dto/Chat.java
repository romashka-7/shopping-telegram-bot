package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Chat {

    private long id;

    public Chat() {
    }

    public long getId() {
        return id;
    }
}