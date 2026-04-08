package org.example;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class zadanie {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Kalkulator  BMI");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        JLabel weightLabel = new JLabel("Waga (kg):");
        weightLabel.setBounds(20, 20, 70, 25);
        frame.add(weightLabel);
        JLabel heightLabel = new JLabel("Wzrost (cm):");
        heightLabel.setBounds(20, 50, 80, 25);
        frame.add(heightLabel);
        JTextField weightField = new JTextField();
        weightField.setBounds(110, 20, 120, 25);
        frame.add(weightField);
        JTextField heightField = new JTextField();
        heightField.setBounds(100, 50, 120, 25);
        frame.add(heightField);
        JButton calculateButton = new JButton("Oblicz");
        calculateButton.setBounds(100, 85, 100, 25);
        frame.add(calculateButton);
        JLabel resultLabel = new JLabel("Wynik: ");
        resultLabel.setBounds(20, 90, 250, 25);
        frame.add(resultLabel);
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double weight = Double.parseDouble(weightField.getText());
                    double heightCm = Double.parseDouble(heightField.getText());
                    double heightM = heightCm / 100.0;
                    double bmi = weight / (heightM * heightM);
                    resultLabel.setText("Wynik BMI: " + String.format("%.2f", bmi));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Błąd: wpisz poprawne liczby!");
                }
            }
        });
        frame.setVisible(true);
    }
}