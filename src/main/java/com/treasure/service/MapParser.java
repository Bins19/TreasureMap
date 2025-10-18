package com.treasure.service;

import com.treasure.domain.Map;
import com.treasure.domain.Mountain;

public class MapParser {

    public static String mapParsingErrorMessage =
            "The input line for a map should be: C - {number of cases in width} - {number of cases in height}";

    public static String mountainParsingErrorMessage =
            "The input line for a mountain should be: M - {horizontal axis} - {vertical axis}";

    public static Map parseMap(String line) {
        if(line.isBlank()) {
            throw new IllegalArgumentException(mapParsingErrorMessage);
        }

        String[] parts = line.split(" - ");
        if(parts.length != 3 || !parts[0].equals("C")) {
            throw new IllegalArgumentException(mapParsingErrorMessage);
        }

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
        return null;
    }

}
