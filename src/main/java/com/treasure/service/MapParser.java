package com.treasure.service;

import com.treasure.domain.Map;
import com.treasure.domain.Mountain;
import com.treasure.domain.Position;
import com.treasure.domain.Treasure;

public class MapParser {

    public static final String mapParsingErrorMessage =
            "The input line for a map should be: C - {number of cases in width} - {number of cases in height}";

    public static final String mountainParsingErrorMessage =
            "The input line for a mountain should be: M - {horizontal axis} - {vertical axis}";

    public static final String treasureParsingErrorMessage =
            "The input line for a treasure should be: T - {horizontal axis} - {vertical axis} - {number of treasures}";

    public MapParser() {}

    public static Map parseMap(String line) {
        String[] parts = checkLineHasThreeParts(line, "C", mapParsingErrorMessage);

        try {
            int width = Integer.parseInt(parts[1]);
            int height = Integer.parseInt(parts[2]);

            if(width <= 0 || height <= 0) {
                throw new NumberFormatException();
            }

            return new Map(width, height);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mapParsingErrorMessage);
        }
    }

    public static Mountain parseMountain(String line) {
        String[] parts = checkLineHasThreeParts(line, "M", mountainParsingErrorMessage);

        try {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);

            if(x < 0 || y < 0) {
                throw new NumberFormatException();
            }

            return new Mountain(new Position(x, y));

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mountainParsingErrorMessage);
        }
    }

    private static String[] checkLineHasThreeParts(String line, String symbol, String errorMessage) {
        if(line == null || line.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }

        String[] parts = line.split(" - ");
        if(parts.length != 3 || !parts[0].equals(symbol)) {
            throw new IllegalArgumentException(errorMessage);
        }

        return parts;
    }

    public static Treasure parseTreasure(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException(treasureParsingErrorMessage);
        }

        String[] parts = line.trim().split(" - ");
        if (parts.length != 4 || !parts[0].equals("T")) {
            throw new IllegalArgumentException(treasureParsingErrorMessage);
        }

        try {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            int count = Integer.parseInt(parts[3]);

            if (x < 0 || y < 0 || count <= 0) {
                throw new NumberFormatException();
            }

            return new Treasure(new Position(x, y), count);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(treasureParsingErrorMessage);
        }
    }

}
