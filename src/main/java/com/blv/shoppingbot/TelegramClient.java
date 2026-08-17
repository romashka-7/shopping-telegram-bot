package com.blv.shoppingbot;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TelegramClient {
    private final String token;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public TelegramClient(String token) {
        this.token = token;
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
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
}
