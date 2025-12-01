package com.example;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
    // Ask the user for the temperature value
        String tempInput = JOptionPane.showInputDialog(null,
                "Enter a temperature value:");

        double tempValue = Double.parseDouble(tempInput);

        // Ask user for the unit
        String unitInput = JOptionPane.showInputDialog(null,
                "Enter the unit of measurement:\n(C for Celsius, F for Fahrenheit, K for Kelvin)");

        char unit = unitInput.toUpperCase().charAt(0);

        double celsius = 0, fahrenheit = 0, kelvin = 0;
        String message = "";

        // Conversion logic + output message control
        if (unit == 'C') {
            celsius = tempValue;
            fahrenheit = (tempValue * 9 / 5) + 32;
            kelvin = tempValue + 273.15;

            message = "Original Value: " + tempValue + "C\n\n"
                    + "Converted Values:\n"
                    + "Fahrenheit: " + fahrenheit + "F\n"
                    + "Kelvin: " + kelvin + " K";
        }
        else if (unit == 'F') {
            fahrenheit = tempValue;
            celsius = (tempValue - 32) * 5 / 9;
            kelvin = celsius + 273.15;

            message = "Original Value: " + tempValue + "F\n\n"
                    + "Converted Values:\n"
                    + "Celsius: " + celsius + "C\n"
                    + "Kelvin: " + kelvin + " K";
        }
        else if (unit == 'K') {
            kelvin = tempValue;
            celsius = tempValue - 273.15;
            fahrenheit = (celsius * 9 / 5) + 32;

            message = "Original Value: " + tempValue + " K\n\n"
                    + "Converted Values:\n"
                    + "Celsius: " + celsius + "C\n"
                    + "Fahrenheit: " + fahrenheit + "F";
        }
        else {
            JOptionPane.showMessageDialog(null, "Invalid unit entered!");
            return;
        }

        // Show final output
        JOptionPane.showMessageDialog(null, message);
    }
}