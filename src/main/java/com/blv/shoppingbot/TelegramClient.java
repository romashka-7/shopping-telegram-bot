package com.blv.shoppingbot;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TelegramClient {
    private final String token;
    private final HttpClient httpClient;

    public TelegramClient(String token) {
        this.token = token;
        this.httpClient = HttpClient.newHttpClient();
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
        System.out.println(response.statusCode());
        System.out.println(response.body());
    }
}
