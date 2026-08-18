package com.blv.shoppingbot.telegram;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.blv.shoppingbot.telegram.dto.SendMessageRequest;
import com.blv.shoppingbot.telegram.dto.GetMeResponse;
import com.blv.shoppingbot.telegram.dto.GetUpdatesResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.blv.shoppingbot.telegram.dto.KeyboardButton;
import com.blv.shoppingbot.telegram.dto.ReplyKeyboardMarkup;

public class TelegramClient {
    private final String token;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public TelegramClient(String token) {
        this.token = token;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public GetUpdatesResponse getUpdates(long offset)
            throws IOException, InterruptedException {

        String url = "https://api.telegram.org/bot"
                + token
                + "/getUpdates?offset="
                + offset
                + "&timeout=30";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        return objectMapper.readValue(
                response.body(),
                GetUpdatesResponse.class
        );
    }

    public void getBotInfo() throws IOException, InterruptedException {
        String url = "https://api.telegram.org/bot" + token + "/getMe";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );
        GetMeResponse getMeResponse =
                objectMapper.readValue(response.body(), GetMeResponse.class);

        System.out.println("HTTP: " + response.statusCode());
        System.out.println("OK: " + getMeResponse.isOk());
        System.out.println("Bot id: " + getMeResponse.getResult().getId());
        System.out.println("Name: " + getMeResponse.getResult().getFirstName());
        System.out.println("Username: " + getMeResponse.getResult().getUsername());
    }

    private void sendMessage(SendMessageRequest sendMessageRequest)
            throws IOException, InterruptedException {

        String url = "https://api.telegram.org/bot"
                + token
                + "/sendMessage";

        String json =
                objectMapper.writeValueAsString(sendMessageRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        System.out.println(
                "sendMessage status: " + response.statusCode()
        );
        System.out.println("sendMessage body: " + response.body());
    }

    public void sendMessage(long chatId, String text)
            throws IOException, InterruptedException {

        SendMessageRequest request =
                new SendMessageRequest(chatId, text);

        sendMessage(request);
    }


    public void sendMessage(
            long chatId,
            String text,
            ReplyKeyboardMarkup keyboard
    ) throws IOException, InterruptedException {

        sendMessage(
                new SendMessageRequest(chatId, text, keyboard)
        );
    }
}
