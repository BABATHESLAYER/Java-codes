package converter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends JFrame implements ActionListener {

    JLabel titleLabel, amountLabel, fromLabel, toLabel, resultLabel;
    JTextField amountField;
    JComboBox<String> fromCurrency, toCurrency;
    JButton convertButton;

    public CurrencyConverter() {

        setTitle("Currency Converter");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        titleLabel = new JLabel("Currency Converter", JLabel.CENTER);
        amountLabel = new JLabel("Amount:");
        fromLabel = new JLabel("From:");
        toLabel = new JLabel("To:");
        resultLabel = new JLabel("Result:");

        amountField = new JTextField();

        String[] currencies = {"INR", "USD", "EUR", "GBP"};
        fromCurrency = new JComboBox<>(currencies);
        toCurrency = new JComboBox<>(currencies);

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);

        add(titleLabel);
        add(new JLabel(""));

        add(amountLabel);
        add(amountField);

        add(fromLabel);
        add(fromCurrency);

        add(toLabel);
        add(toCurrency);

        add(convertButton);
        add(new JLabel(""));

        add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            double amount = Double.parseDouble(amountField.getText());

            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            double result = convert(amount, from, to);

            resultLabel.setText("Result: " + String.format("%.2f", result) + " " + to);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid amount!");
        }
    }

    private double convert(double amount, String from, String to) {

        double inrRate = 1.0;
        double usdRate = 83.0;
        double eurRate = 90.0;
        double gbpRate = 105.0;

        double amountInINR = 0;

        switch (from) {
            case "INR":
                amountInINR = amount;
                break;
            case "USD":
                amountInINR = amount * usdRate;
                break;
            case "EUR":
                amountInINR = amount * eurRate;
                break;
            case "GBP":
                amountInINR = amount * gbpRate;
                break;
        }

        switch (to) {
            case "INR":
                return amountInINR;
            case "USD":
                return amountInINR / usdRate;
            case "EUR":
                return amountInINR / eurRate;
            case "GBP":
                return amountInINR / gbpRate;
        }

        return amount;
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}