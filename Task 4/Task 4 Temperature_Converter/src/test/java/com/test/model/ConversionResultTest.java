package com.test.model;

import org.junit.jupiter.api.*;

import com.temperature.model.ConversionDirection;
import com.temperature.model.ConversionResult;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("ConversionResult – Model Tests")
class ConversionResultTest {

    @Test
    @DisplayName("getters return constructed values")
    void gettersReturnCorrectValues() {
        ConversionResult result = new ConversionResult(100.0, 212.0, ConversionDirection.CELSIUS_TO_FAHRENHEIT);

        assertEquals(100.0, result.getInputValue(),  0.001);
        assertEquals(212.0, result.getOutputValue(), 0.001);
        assertEquals(ConversionDirection.CELSIUS_TO_FAHRENHEIT, result.getDirection());
    }

    @Test
    @DisplayName("toString contains input and output units")
    void toStringContainsUnits() {
        ConversionResult result = new ConversionResult(0.0, 32.0, ConversionDirection.CELSIUS_TO_FAHRENHEIT);
        String s = result.toString();

        assertTrue(s.contains("C"));
        assertTrue(s.contains("F"));
    }

    @Test
    @DisplayName("ConversionDirection enum labels are non-null")
    void directionLabelsNonNull() {
        for (ConversionDirection dir : ConversionDirection.values()) {
            assertNotNull(dir.getLabel());
            assertNotNull(dir.getFromUnit());
            assertNotNull(dir.getToUnit());
        }
    }
}