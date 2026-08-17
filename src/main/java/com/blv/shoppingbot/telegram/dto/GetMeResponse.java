package com.blv.shoppingbot.telegram.dto;

public class GetMeResponse {

    private boolean ok;
    private BotInfo result;

    public GetMeResponse() {
    }

    public boolean isOk() {
        return ok;
    }

    public BotInfo getResult() {
        return result;
    }
}