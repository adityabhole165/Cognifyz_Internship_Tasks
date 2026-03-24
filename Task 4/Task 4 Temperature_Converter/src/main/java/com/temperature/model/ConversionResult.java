package com.temperature.model;


public class ConversionResult {

    private final double             inputValue;
    private final double             outputValue;
    private final ConversionDirection direction;

    public ConversionResult(double inputValue, double outputValue, ConversionDirection direction) {
        this.inputValue  = inputValue;
        this.outputValue = outputValue;
        this.direction   = direction;
    }

    public double             getInputValue()  { return inputValue;  }
    public double             getOutputValue() { return outputValue; }
    public ConversionDirection getDirection()  { return direction;   }

    @Override
    public String toString() {
        return String.format("%.4f °%s  →  %.4f °%s",
            inputValue,  direction.getFromUnit(),
            outputValue, direction.getToUnit());
    }
}