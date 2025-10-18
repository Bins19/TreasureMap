package com.treasure.service;

import com.treasure.domain.Adventurer;
import com.treasure.domain.Map;
import com.treasure.domain.Mountain;
import com.treasure.domain.Movement;
import com.treasure.domain.Orientation;
import com.treasure.domain.Position;
import com.treasure.domain.Treasure;

import java.util.ArrayDeque;
import java.util.Queue;

public class MapParser {

    public static final String MAP_PARSING_ERROR_MESSAGE =
            "The input line for a map should be: C - {number of cases in width} - {number of cases in height}";

    public static final String MOUNTAIN_PARSING_ERROR_MESSAGE =
            "The input line for a mountain should be: M - {horizontal axis} - {vertical axis}";

    public static final String TREASURE_PARSING_ERROR_MESSAGE =
            "The input line for a treasure should be: T - {horizontal axis} - {vertical axis} - {number of treasures}";

    public static final String ADVENTURER_PARSING_ERROR_MESSAGE =
            "The input line for an adventurer should be: A - {name} - {horizontal axis} - {vertical axis} - {orientation} - {movements}";

    private MapParser() {}

    public static Map parseMap(String line) {
        String[] parts = checkLineFormat(line, "C", 3, MAP_PARSING_ERROR_MESSAGE);

        try {
            int width = Integer.parseInt(parts[1]);
            int height = Integer.parseInt(parts[2]);

            if(width <= 0 || height <= 0) {
                throw new NumberFormatException();
            }

            return new Map(width, height);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(MAP_PARSING_ERROR_MESSAGE);
        }
    }

    public static Mountain parseMountain(String line) {
        String[] parts = checkLineFormat(line, "M", 3, MOUNTAIN_PARSING_ERROR_MESSAGE);

        try {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);

            if(x < 0 || y < 0) {
                throw new NumberFormatException();
            }

            return new Mountain(new Position(x, y));

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(MOUNTAIN_PARSING_ERROR_MESSAGE);
        }
    }

    public static Treasure parseTreasure(String line) {
        String[] parts = checkLineFormat(line, "T", 4, TREASURE_PARSING_ERROR_MESSAGE);

        try {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            int count = Integer.parseInt(parts[3]);

            if (x < 0 || y < 0 || count <= 0) {
                throw new NumberFormatException();
            }

            return new Treasure(new Position(x, y), count);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(TREASURE_PARSING_ERROR_MESSAGE);
        }
    }

    public static Adventurer parseAdventurer(String line) {
        String[] parts = checkLineFormat(line, "A", 6, ADVENTURER_PARSING_ERROR_MESSAGE);

        try {
            int x = Integer.parseInt(parts[2]);
            int y = Integer.parseInt(parts[3]);
            String orientationValue = parts[4];
            String movementsStr = parts[5];
            String name = parts[1];

            if (name.isEmpty() || x < 0 || y < 0 || movementsStr.isEmpty()) {
                throw new NumberFormatException();
            }

            Orientation orientation = Orientation.parse(orientationValue);

            Queue<Movement> movements = new ArrayDeque<>();
            for (char c : movementsStr.toCharArray()) {
                movements.add(Movement.parse(c));
            }

            return new Adventurer(new Position(x, y), orientation, movements, name);

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ADVENTURER_PARSING_ERROR_MESSAGE);
        }
    }

    private static String[] checkLineFormat(String line, String symbol, int numberParts, String errorMessage) {
        if(line == null || line.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }

        String[] parts = line.split(" - ");
        if(parts.length != numberParts || !parts[0].equals(symbol)) {
            throw new IllegalArgumentException(errorMessage);
        }

        return parts;
    }

    public static Map parseFile(String file) {
        try {
            java.util.List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Path.of(file));
            Map map = null;

            for (String line : lines) {
                if (line.isBlank()) continue;

                if (line.startsWith("C")) {
                    map = parseMap(line);
                } else if (line.startsWith("M")) {
                    Mountain mountain = parseMountain(line);
                    map.getCell(mountain.position()).getElements().add(mountain);
                } else if (line.startsWith("T")) {
                    Treasure treasure = parseTreasure(line);
                    map.getCell(treasure.position()).getElements().add(treasure);
                } else if (line.startsWith("A")) {
                    Adventurer adventurer = parseAdventurer(line);
                    map.getAdventurers().add(adventurer);
                }
            }

            if (map == null) {
                throw new IllegalArgumentException("No map line (C - ...) found in file");
            }

            return map;

        } catch (java.io.IOException e) {
            throw new RuntimeException("Error reading file: " + file, e);
        }
    }

}
