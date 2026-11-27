package org.example.project;

import java.util.Random;

public class PickupCode {

    private final Random random = new Random();

    public int getCode() {
        return random.nextInt(1000, 10000);
    }
}
