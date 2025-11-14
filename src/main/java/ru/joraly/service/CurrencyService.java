package ru.joraly.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CurrencyService {

    private Map<String, Double> exchangeRates;

    public CurrencyService() {
        initializeExchangeRates();
    }

    private void initializeExchangeRates() {
        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 0.011);
        exchangeRates.put("EUR", 0.010);
        exchangeRates.put("GBP", 0.0085);
        exchangeRates.put("JPY", 1.61);
        exchangeRates.put("CNY", 0.078);
        exchangeRates.put("KZT", 4.94);
    }

    public double convertRUBToCurrency(double rubles, String currency) {
        if (exchangeRates.containsKey(currency)) {
            return rubles * exchangeRates.get(currency);
        }
        return 0.0;
    }

    public List<String> getSupportedCurrencies() {
        List<String> currencies = new ArrayList<>();
        currencies.add("USD");
        currencies.add("EUR");
        currencies.add("GBP");
        currencies.add("JPY");
        currencies.add("CNY");
        currencies.add("KZT");
        return currencies;
    }
}