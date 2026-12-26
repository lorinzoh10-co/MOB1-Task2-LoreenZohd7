package com.example.tipcalculator;

/**
 * The tip math, kept apart from the screen so it can be unit tested.
 */
public final class TipCalculator {

    private TipCalculator() {
    }

    /**
     * Returns the tip for the bill. If roundUp is true the tip is rounded up to the next whole number.
     */
    public static double calculateTip(double amount, double tipPercent, boolean roundUp) {
        // Multiply first, then divide: 650 * 12 / 100 gives exactly 78.0
        double tip = amount * tipPercent / 100;
        if (roundUp) {
            tip = Math.ceil(tip);
        }
        return tip;
    }

    /**
     * Reads a number typed by the user. Empty or invalid text counts as 0.
     * Arabic digits (١٢٫٥) and a comma as decimal separator are accepted too.
     */
    public static double parseNumber(CharSequence text) {
        if (text == null) {
            return 0.0;
        }
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '\u0660' && c <= '\u0669') {          // Arabic-Indic digits
                normalized.append((char) ('0' + (c - '\u0660')));
            } else if (c >= '\u06F0' && c <= '\u06F9') {   // Extended Arabic-Indic digits
                normalized.append((char) ('0' + (c - '\u06F0')));
            } else if (c == '\u066B' || c == ',') {        // Arabic decimal separator or comma
                normalized.append('.');
            } else {
                normalized.append(c);
            }
        }
        try {
            return Double.parseDouble(normalized.toString().trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
