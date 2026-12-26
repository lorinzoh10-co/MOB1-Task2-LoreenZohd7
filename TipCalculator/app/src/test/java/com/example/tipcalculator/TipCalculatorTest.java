package com.example.tipcalculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TipCalculatorTest {

    @Test
    public void calculateTip_withoutRoundUp() {
        assertEquals(82.80, TipCalculator.calculateTip(690, 12, false), 0.001);
    }

    @Test
    public void calculateTip_roundUp_wholeNumber() {
        assertEquals(78.0, TipCalculator.calculateTip(650, 12, true), 0.0);
    }

    @Test
    public void calculateTip_roundUp_fraction() {
        assertEquals(83.0, TipCalculator.calculateTip(690, 12, true), 0.0);
    }

    @Test
    public void parseNumber_emptyOrInvalid_isZero() {
        assertEquals(0.0, TipCalculator.parseNumber(""), 0.0);
        assertEquals(0.0, TipCalculator.parseNumber("."), 0.0);
    }

    @Test
    public void parseNumber_arabicDigits() {
        assertEquals(12.5, TipCalculator.parseNumber("\u0661\u0662\u066B\u0665"), 0.0);
    }
}
