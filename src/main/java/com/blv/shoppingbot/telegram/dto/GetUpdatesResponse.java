package com.blv.shoppingbot.telegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetUpdatesResponse {

    private boolean ok;
    private List<Update> result;

    public GetUpdatesResponse() {
    }

    public boolean isOk() {
        return ok;
    }

    public List<Update> getResult() {
        return result;
    }
}