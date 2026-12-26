package com.example.diceroller;

import java.util.Random;

/**
 * A dice with a fixed number of sides.
 */
public class Dice {

    private final int numSides;
    private final Random random = new Random();

    public Dice(int numSides) {
        this.numSides = numSides;
    }

    /**
     * Returns a random number from 1 to numSides (inclusive).
     */
    public int roll() {
        return random.nextInt(numSides) + 1;
    }
}
