package org.example.prog2_uebung10_eileenvirginia;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox; import javafx.scene.control.Label; import javafx.scene.control.TextField; import java.net.URL;
import java.util.ResourceBundle;

public class CurrencyController implements Initializable{
    @FXML
    private TextField amountField;
    @FXML
    private ComboBox<String> sourceCurrencyBox; @FXML
    private ComboBox<String> targetCurrencyBox; @FXML
    private CheckBox autoRefreshCheckbox; @FXML
    private Label resultLabel;
    private CurrencyModel model;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) { // Model initialisieren
        model = new CurrencyModel();
// ComboBoxen mit verfügbaren Währungen füllen
        sourceCurrencyBox.getItems().addAll(model.getAvailableCurrencies());
        targetCurrencyBox.getItems().addAll(model.getAvailableCurrencies());
// Standardwerte setzen (optional)
        sourceCurrencyBox.setValue("EUR");
        targetCurrencyBox.setValue("USD");
        autoRefresh();
    }
    @FXML
    private void handleConvert() {
        try {
        // Eingaben validieren
            String amountText = amountField.getText();
            if (amountText == null || amountText.trim().isEmpty()) {
                resultLabel.setText("Bitte Betrag eingeben!");
                return;
            }
            String sourceCurrency = sourceCurrencyBox.getValue();
            String targetCurrency = targetCurrencyBox.getValue();
            if (sourceCurrency == null || targetCurrency == null) {
                resultLabel.setText("Bitte beide Währungen auswählen!");
                return;
            }
            double amount = Double.parseDouble(amountText); // Betrag parsen und umrechnen
            if (amount < 0) {
                resultLabel.setText("Betrag muss positiv sein!");
                return;
            }
            double result = model.convert(amount, sourceCurrency, targetCurrency); //Umrechnung (Model)
            resultLabel.setText(String.format("%.2f %s", result, targetCurrency));//Ergebnis zeigen (View)
        } catch (NumberFormatException e) {
            resultLabel.setText("Ungültige Eingabe! Bitte nur Zahlen verwenden.");
        } catch (IllegalArgumentException e) {
            resultLabel.setText("Fehler: " + e.getMessage());
        }
    }
    @FXML
    private void handleSwap(){
        String source = sourceCurrencyBox.getValue();
        String target = targetCurrencyBox.getValue();
        sourceCurrencyBox.setValue(target);
        targetCurrencyBox.setValue(source);
    }

    @FXML
    private void autoRefresh(){
        //Listener auf Textfeld und Comboboxen
        amountField.textProperty().addListener((obs, oldVal, newVal) -> {
                if(autoRefreshCheckbox != null && autoRefreshCheckbox.isSelected()){handleConvert();}});
        sourceCurrencyBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if(autoRefreshCheckbox != null && autoRefreshCheckbox.isSelected()){handleConvert();}});
        targetCurrencyBox.valueProperty().addListener((obs,oldVal, newVal) -> {
            if(autoRefreshCheckbox != null && autoRefreshCheckbox.isSelected()){handleConvert();}});
    }

}