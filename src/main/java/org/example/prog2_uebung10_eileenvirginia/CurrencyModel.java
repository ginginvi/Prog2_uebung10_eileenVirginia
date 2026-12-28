package org.example.prog2_uebung10_eileenvirginia;
import java.util.*;

public class CurrencyModel {
    private final Map<String, Double> exchangeRates;
    public CurrencyModel() {
        this.exchangeRates = new HashMap<>(); initializeRates();
    }
    private void initializeRates() {
        // Beispielhafte Wechselkurse (Basis: EUR)
        exchangeRates.put("EUR-USD", 1.12); // hier zwei weitere Beispiele
    }
    public Set<String> getAvailableCurrencies() {
        Set<String> currencies = new HashSet<>(); currencies.add("EUR");
        // hier Ihre eig. Beispiele adden
        return currencies;
    }
    public double convert(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        String key = fromCurrency + "-" + toCurrency;
        Double rate = exchangeRates.get(key);
        if (rate == null) {
            throw new IllegalArgumentException("Keine Wechselkurs-Information für " + key );
        }
        return amount * rate;
    }
}