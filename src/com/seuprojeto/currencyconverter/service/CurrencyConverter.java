package com.seuprojeto.currencyconverter.service;

import com.seuprojeto.currencyconverter.model.CurrencyResponse;

public class CurrencyConverter {
    public double convert(double amount, String to, CurrencyResponse response) {
        Double rate = response.getRates().get(to);

        if (rate == null) {
            throw new IllegalArgumentException("Taxa de câmbio para " + to + " não encontrada.");
        }

        return amount * rate;
    }
}
