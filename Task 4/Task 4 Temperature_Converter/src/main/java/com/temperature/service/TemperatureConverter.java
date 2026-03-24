package com.temperature.service;



public class TemperatureConverter {

  
    public static final double ABSOLUTE_ZERO_CELSIUS    = -273.15;
    public static final double ABSOLUTE_ZERO_FAHRENHEIT = -459.67;

   
    public double celsiusToFahrenheit(double celsius) {
        validateCelsius(celsius);
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        validateFahrenheit(fahrenheit);
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

   
    public double celsiusToKelvin(double celsius) {
        validateCelsius(celsius);
        return celsius + 273.15;
    }

    
     
    public double kelvinToCelsius(double kelvin) {
        validateKelvin(kelvin);
        return kelvin - 273.15;
    }

    
    public double fahrenheitToKelvin(double fahrenheit) {
        validateFahrenheit(fahrenheit);
        return (fahrenheit - 32.0) * 5.0 / 9.0 + 273.15;
    }

  
    public double kelvinToFahrenheit(double kelvin) {
        validateKelvin(kelvin);
        return (kelvin - 273.15) * 9.0 / 5.0 + 32.0;
    }

       public double round(double value, int decimalPlaces) {
        double factor = Math.pow(10, decimalPlaces);
        return Math.round(value * factor) / factor;
    }

   

    private void validateCelsius(double celsius) {
        if (celsius < ABSOLUTE_ZERO_CELSIUS) {
            throw new IllegalArgumentException(
                String.format("Temperature %.2f°C is below absolute zero (%.2f°C).",
                    celsius, ABSOLUTE_ZERO_CELSIUS));
        }
    }

    private void validateFahrenheit(double fahrenheit) {
        if (fahrenheit < ABSOLUTE_ZERO_FAHRENHEIT) {
            throw new IllegalArgumentException(
                String.format("Temperature %.2f°F is below absolute zero (%.2f°F).",
                    fahrenheit, ABSOLUTE_ZERO_FAHRENHEIT));
        }
    }

    private void validateKelvin(double kelvin) {
        if (kelvin < 0) {
            throw new IllegalArgumentException(
                String.format("Temperature %.2f K is below absolute zero (0 K).", kelvin));
        }
    }
}