package com.temperature.app;

import com.temperature.model.ConversionDirection;
import com.temperature.model.ConversionResult;
import com.temperature.service.TemperatureConverter;

import java.util.Scanner;


public class TemperatureConverterApp {

    private final TemperatureConverter converter;
    private final Scanner              scanner;

    public TemperatureConverterApp() {
        this.converter = new TemperatureConverter();
        this.scanner   = new Scanner(System.in);
    }

   

    public static void main(String[] args) {
        new TemperatureConverterApp().run();
    }

  

    public void run() {
        printBanner();

        boolean continueProgram = true;
        while (continueProgram) {
            ConversionDirection direction = askDirection();
            double              input     = askTemperature(direction);
            ConversionResult    result    = performConversion(direction, input);

            printResult(result);
            continueProgram = askContinue();
        }

        System.out.println("\n  Thank you for using Temperature Converter. Goodbye!\n");
        scanner.close();
    }

    

    private ConversionDirection askDirection() {
        ConversionDirection[] values = ConversionDirection.values();

        System.out.println("\n  Choose Conversion Direction ");
        for (int i = 0; i < values.length; i++) {
            System.out.printf("    %d. %-30s %n", i + 1, values[i].getLabel());
        }
        System.out.println(" ");
        System.out.print("  Enter choice (1-" + values.length + "): ");

        int choice = readInt(1, values.length);
        return values[choice - 1];
    }

   

    private double askTemperature(ConversionDirection direction) {
        System.out.printf("%n  Enter temperature in %s: ", direction.getFromUnit());
        return readDouble();
    }

 

    private ConversionResult performConversion(ConversionDirection direction, double value) {
        double result;
        switch (direction) {
            case CELSIUS_TO_FAHRENHEIT: result = converter.celsiusToFahrenheit(value); break;
            case FAHRENHEIT_TO_CELSIUS: result = converter.fahrenheitToCelsius(value); break;
            case CELSIUS_TO_KELVIN:     result = converter.celsiusToKelvin(value);     break;
            case KELVIN_TO_CELSIUS:     result = converter.kelvinToCelsius(value);     break;
            case FAHRENHEIT_TO_KELVIN:  result = converter.fahrenheitToKelvin(value);  break;
            case KELVIN_TO_FAHRENHEIT:  result = converter.kelvinToFahrenheit(value);  break;
            default: throw new IllegalStateException("Unknown direction: " + direction);
        }
        return new ConversionResult(value, converter.round(result, 4), direction);
    }

  

    private void printResult(ConversionResult result) {
        System.out.println("\n  ");
        System.out.println("             CONVERSION RESULT          ");
        System.out.println("  ");
        System.out.printf( "    %s%n", padRight(result.toString(), 38) + " ");
        System.out.println("  ");
    }


    private boolean askContinue() {
        System.out.print("\n  Convert another temperature? (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }



    private int readInt(int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) return value;
                System.out.printf("  Please enter a number between %d and %d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("  Invalid input. Enter a number: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  Invalid input. Enter a numeric temperature: ");
            }
        }
    }

    private void printBanner() {
        System.out.println("\n ");
        System.out.println("        TEMPERATURE CONVERTER      ");
        System.out.println("     Celsius | Fahrenheit | Kelvin   ");
        System.out.println("  ");
    }

    private String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }
}