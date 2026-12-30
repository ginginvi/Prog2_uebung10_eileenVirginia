package org.example.prog2_uebung10_eileenvirginia;
import java.util.*;

public class CurrencyModel {
    private final Map<String, Double> exchangeRates;
    public CurrencyModel() {
        this.exchangeRates = new HashMap<>(); initializeRates();
    }
    private void initializeRates() {
        // Beispielhafte Wechselkurse (Basis: EUR)
//        exchangeRates.put("EUR-USD", 1.07); // hier weitere Beispiele
//        exchangeRates.put("USD-EUR", 0.94);
//        exchangeRates.put("EUR-NZD", 1.99);
//        exchangeRates.put("NZD-EUR", 0.50);
//        exchangeRates.put("EUR-GBP", 0.83);
//        exchangeRates.put("GBP-EUR", 1.19);
//        exchangeRates.put("EUR-JPY", 173.67);
//        exchangeRates.put("JPY-EUR", 0.0057);
//        exchangeRates.put("EUR-ZAR", 19.07);
//        exchangeRates.put("ZAR-EUR", 0.0524);
//        //-->aktuell umrechnung nur über EUR möglich

        //so umrechnung von jeder währung in jede andere die wir vorgeben (Umrechnungen nur ungefähr)
        exchangeRates.put("EUR-USD", 1.07);
        exchangeRates.put("EUR-NZD", 1.99);
        exchangeRates.put("EUR-GBP", 0.83);
        exchangeRates.put("EUR-JPY", 173.67);
        exchangeRates.put("EUR-ZAR", 19.07);

        exchangeRates.put("USD-EUR", 0.94);
        exchangeRates.put("USD-NZD", 1.8706);
        exchangeRates.put("USD-GBP", 0.7802);
        exchangeRates.put("USD-JPY", 163.25);
        exchangeRates.put("USD-ZAR", 17.926);

        exchangeRates.put("NZD-EUR", 0.50);
        exchangeRates.put("NZD-USD", 0.5350);
        exchangeRates.put("NZD-GBP", 0.4150);
        exchangeRates.put("NZD-JPY", 86.835);
        exchangeRates.put("NZD-ZAR", 9.535);

        exchangeRates.put("GBP-EUR", 1.19);
        exchangeRates.put("GBP-USD", 1.2733);
        exchangeRates.put("GBP-NZD", 2.3681);
        exchangeRates.put("GBP-JPY", 206.67);
        exchangeRates.put("GBP-ZAR", 22.693);

        exchangeRates.put("JPY-EUR", 0.0057);
        exchangeRates.put("JPY-USD", 0.006099);
        exchangeRates.put("JPY-NZD", 0.011343);
        exchangeRates.put("JPY-GBP", 0.004731);
        exchangeRates.put("JPY-ZAR", 0.10870);

        exchangeRates.put("ZAR-EUR", 0.0524);
        exchangeRates.put("ZAR-USD", 0.05605);
        exchangeRates.put("ZAR-NZD", 0.10424);
        exchangeRates.put("ZAR-GBP", 0.04347);
        exchangeRates.put("ZAR-JPY", 9.098);
    }
    public Set<String> getAvailableCurrencies() {
        Set<String> currencies = new HashSet<>();
        currencies.add("EUR");
        currencies.add("USD");
        currencies.add("NZD");
        currencies.add("GBP");
        currencies.add("JPY");
        currencies.add("ZAR");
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