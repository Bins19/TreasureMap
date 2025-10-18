package com.treasure.domain;

public enum Orientation {

    NORTH,
    SOUTH,
    EAST,
    WEST;

    public static Orientation parse(String value) {
        return switch (value) {
            case "N" -> NORTH;
            case "S" -> SOUTH;
            case "E" -> EAST;
            case "W" -> WEST;
            default -> throw new IllegalArgumentException("Invalid orientation: " + value);
        };
    }

}
