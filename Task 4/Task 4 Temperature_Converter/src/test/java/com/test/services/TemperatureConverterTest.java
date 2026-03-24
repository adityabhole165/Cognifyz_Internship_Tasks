package com.test.services;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.temperature.service.TemperatureConverter;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("TemperatureConverter – Unit Tests")
class TemperatureConverterTest {

    private TemperatureConverter converter;

    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

   

    @Nested
    @DisplayName("Celsius → Fahrenheit")
    class CelsiusToFahrenheit {

        @Test
        @DisplayName("Freezing point: 0°C = 32°F")
        void freezingPoint() {
            assertEquals(32.0, converter.celsiusToFahrenheit(0), 0.001);
        }

        @Test
        @DisplayName("Boiling point: 100°C = 212°F")
        void boilingPoint() {
            assertEquals(212.0, converter.celsiusToFahrenheit(100), 0.001);
        }

        @Test
        @DisplayName("Body temp: 37°C ≈ 98.6°F")
        void bodyTemperature() {
            assertEquals(98.6, converter.celsiusToFahrenheit(37), 0.01);
        }

        @Test
        @DisplayName("Negative: -40°C = -40°F  (crossover point)")
        void crossoverPoint() {
            assertEquals(-40.0, converter.celsiusToFahrenheit(-40), 0.001);
        }

        @Test
        @DisplayName("Absolute zero: -273.15°C = -459.67°F")
        void absoluteZero() {
            assertEquals(-459.67, converter.celsiusToFahrenheit(-273.15), 0.01);
        }
    }

  

    @Nested
    @DisplayName("Fahrenheit → Celsius")
    class FahrenheitToCelsius {

        @Test
        @DisplayName("Freezing point: 32°F = 0°C")
        void freezingPoint() {
            assertEquals(0.0, converter.fahrenheitToCelsius(32), 0.001);
        }

        @Test
        @DisplayName("Boiling point: 212°F = 100°C")
        void boilingPoint() {
            assertEquals(100.0, converter.fahrenheitToCelsius(212), 0.001);
        }

        @Test
        @DisplayName("Crossover point: -40°F = -40°C")
        void crossoverPoint() {
            assertEquals(-40.0, converter.fahrenheitToCelsius(-40), 0.001);
        }

        @Test
        @DisplayName("Room temp: 72°F ≈ 22.22°C")
        void roomTemperature() {
            assertEquals(22.22, converter.fahrenheitToCelsius(72), 0.01);
        }
    }

  

    @Nested
    @DisplayName("Celsius ↔ Kelvin")
    class CelsiusKelvin {

        @Test
        @DisplayName("0°C = 273.15 K")
        void zeroCelsius() {
            assertEquals(273.15, converter.celsiusToKelvin(0), 0.001);
        }

        @Test
        @DisplayName("100°C = 373.15 K")
        void hundredCelsius() {
            assertEquals(373.15, converter.celsiusToKelvin(100), 0.001);
        }

        @Test
        @DisplayName("273.15 K = 0°C")
        void kelvinToZeroCelsius() {
            assertEquals(0.0, converter.kelvinToCelsius(273.15), 0.001);
        }

        @Test
        @DisplayName("0 K = -273.15°C (absolute zero)")
        void absoluteZeroKelvin() {
            assertEquals(-273.15, converter.kelvinToCelsius(0), 0.001);
        }
    }



    @Nested
    @DisplayName("Fahrenheit ↔ Kelvin")
    class FahrenheitKelvin {

        @Test
        @DisplayName("32°F = 273.15 K")
        void freezingPoint() {
            assertEquals(273.15, converter.fahrenheitToKelvin(32), 0.001);
        }

        @Test
        @DisplayName("212°F = 373.15 K")
        void boilingPoint() {
            assertEquals(373.15, converter.fahrenheitToKelvin(212), 0.001);
        }

        @Test
        @DisplayName("273.15 K = 32°F")
        void kelvinToFreezing() {
            assertEquals(32.0, converter.kelvinToFahrenheit(273.15), 0.001);
        }

        @Test
        @DisplayName("373.15 K = 212°F")
        void kelvinToBoiling() {
            assertEquals(212.0, converter.kelvinToFahrenheit(373.15), 0.001);
        }
    }

   
    @Nested
    @DisplayName("Validation – Below Absolute Zero")
    class Validation {

        @Test
        @DisplayName("celsiusToFahrenheit rejects below -273.15°C")
        void rejectBelowAbsoluteZeroCelsius() {
            assertThrows(IllegalArgumentException.class,
                () -> converter.celsiusToFahrenheit(-300));
        }

        @Test
        @DisplayName("fahrenheitToCelsius rejects below -459.67°F")
        void rejectBelowAbsoluteZeroFahrenheit() {
            assertThrows(IllegalArgumentException.class,
                () -> converter.fahrenheitToCelsius(-500));
        }

        @Test
        @DisplayName("kelvinToCelsius rejects negative Kelvin")
        void rejectNegativeKelvin() {
            assertThrows(IllegalArgumentException.class,
                () -> converter.kelvinToCelsius(-1));
        }

        @Test
        @DisplayName("Exception message contains the bad value")
        void exceptionMessageContainsBadValue() {
            IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> converter.celsiusToFahrenheit(-999));
            assertTrue(ex.getMessage().contains("-999"));
        }
    }

   

    @ParameterizedTest(name = "{0}°C → {1}°F")
    @CsvSource({
        "-273.15, -459.67",
        "  -40.0,   -40.0",
        "    0.0,    32.0",
        "   20.0,    68.0",
        "   37.0,    98.6",
        "  100.0,   212.0"
    })
    @DisplayName("Parameterised: Celsius → Fahrenheit")
    void parameterisedCelsiusToFahrenheit(double celsius, double expectedFahrenheit) {
        assertEquals(expectedFahrenheit, converter.celsiusToFahrenheit(celsius), 0.05);
    }

    @ParameterizedTest(name = "{0}°F → {1}°C")
    @CsvSource({
        "-459.67, -273.15",
        "  -40.0,   -40.0",
        "   32.0,     0.0",
        "   68.0,    20.0",
        "  212.0,   100.0"
    })
    @DisplayName("Parameterised: Fahrenheit → Celsius")
    void parameterisedFahrenheitToCelsius(double fahrenheit, double expectedCelsius) {
        assertEquals(expectedCelsius, converter.fahrenheitToCelsius(fahrenheit), 0.05);
    }

    

    @Test
    @DisplayName("round(98.6666, 2) = 98.67")
    void roundTwoDecimal() {
        assertEquals(98.67, converter.round(98.6666, 2), 0.0001);
    }

    @Test
    @DisplayName("round(98.6666, 0) = 99.0")
    void roundZeroDecimal() {
        assertEquals(99.0, converter.round(98.6666, 0), 0.0001);
    }

   
    @Test
    @DisplayName("Roundtrip: C → F → C should return original value")
    void roundtripCelsiusFahrenheit() {
        double original  = 25.0;
        double fahrenheit = converter.celsiusToFahrenheit(original);
        double backToCelsius = converter.fahrenheitToCelsius(fahrenheit);
        assertEquals(original, backToCelsius, 0.0001);
    }

    @Test
    @DisplayName("Roundtrip: F → K → F should return original value")
    void roundtripFahrenheitKelvin() {
        double original = 98.6;
        double kelvin   = converter.fahrenheitToKelvin(original);
        double back     = converter.kelvinToFahrenheit(kelvin);
        assertEquals(original, back, 0.0001);
    }
}