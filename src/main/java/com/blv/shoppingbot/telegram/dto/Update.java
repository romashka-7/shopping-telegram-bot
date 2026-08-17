package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Update {

    @JsonProperty("update_id")
    private long updateId;

    private Message message;

    public Update() {
    }

    public long getUpdateId() {
        return updateId;
    }

    public Message getMessage() {
        return message;
    }
}