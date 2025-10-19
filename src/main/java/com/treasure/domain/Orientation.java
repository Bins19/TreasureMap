package com.treasure.domain;

public enum Orientation {

    NORTH("N"),
    SOUTH("S"),
    EAST("E"),
    WEST("O");

    private final String value;

    private Orientation(String value) {
        this.value = value;
    }

    public static Orientation parse(String value) {
        return switch (value) {
            case "N" -> NORTH;
            case "S" -> SOUTH;
            case "E" -> EAST;
            case "O" -> WEST;
            default -> throw new IllegalArgumentException("Invalid orientation: " + value);
        };
    }

    @Override
    public String toString() {
        return this.value;
    }

}
