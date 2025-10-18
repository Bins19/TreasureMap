package com.treasure.domain;

public enum Movement {

    ADVANCE,
    LEFT,
    RIGHT;

    public static Movement parse(char c) {
        return switch (c) {
            case 'A' -> ADVANCE;
            case 'G' -> LEFT;
            case 'D' -> RIGHT;
            default -> throw new IllegalArgumentException("Invalid movement: " + c);
        };
    }

}
