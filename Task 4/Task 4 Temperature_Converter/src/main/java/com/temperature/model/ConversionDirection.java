package com.temperature.model;


public enum ConversionDirection {

    CELSIUS_TO_FAHRENHEIT("Celsius → Fahrenheit", "C", "F"),
    FAHRENHEIT_TO_CELSIUS("Fahrenheit → Celsius", "F", "C"),
    CELSIUS_TO_KELVIN   ("Celsius → Kelvin",      "C", "K"),
    KELVIN_TO_CELSIUS   ("Kelvin → Celsius",       "K", "C"),
    FAHRENHEIT_TO_KELVIN("Fahrenheit → Kelvin",    "F", "K"),
    KELVIN_TO_FAHRENHEIT("Kelvin → Fahrenheit",    "K", "F");

    private final String label;
    private final String fromUnit;
    private final String toUnit;

    ConversionDirection(String label, String fromUnit, String toUnit) {
        this.label    = label;
        this.fromUnit = fromUnit;
        this.toUnit   = toUnit;
    }

    public String getLabel()    { return label;    }
    public String getFromUnit() { return fromUnit; }
    public String getToUnit()   { return toUnit;   }

    @Override
    public String toString() {
        return label;
    }
}