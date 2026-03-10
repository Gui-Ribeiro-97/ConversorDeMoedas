package com.seuprojeto.currencyconverter.service;

import com.google.gson.Gson;
import com.seuprojeto.currencyconverter.model.CurrencyResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CurrencyService {
    private static final String API_KEY = "df36b1040b3e5e5bfb62a70c"; // sua chave
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public CurrencyResponse getRates(String baseCurrency) throws IOException, InterruptedException {
        String url = API_URL + baseCurrency;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro na requisição. Código: " + response.statusCode());
        }

        Gson gson = new Gson();
        return gson.fromJson(response.body(), CurrencyResponse.class);
    }
}
