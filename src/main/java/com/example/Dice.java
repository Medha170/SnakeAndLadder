package com.example;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    private static final Dice INSTANCE = new Dice(6);

    private final int faces;

    private Dice(int faces) {
        this.faces = faces;
    }

    public static Dice getInstance() {
        return INSTANCE;
    }

    public int roll() {
        return ThreadLocalRandom.current().nextInt(1, faces + 1);
    }
}
