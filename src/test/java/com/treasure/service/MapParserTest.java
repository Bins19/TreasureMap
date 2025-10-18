package com.treasure.service;

import com.treasure.domain.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class MapParserTest {

    @Test
    void parseMap_shouldCreateMap_whenInputsAreCorrect() {
        String line = "C - 3 - 4";
        Map map = MapParser.parseMap(line);
        assertNotNull(map);
        assertEquals(3, map.getWidth());
        assertEquals(4, map.getHeight());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "C - 0 - F",
            "C - -4 - -7",
            "C - 5 - 3.5",
            "C -   2 - 5 ",
            "M - 3 - 4",
            "C , 3 , 4"
    })
    void parseMap_shouldThrowException_whenInputsAreIncorrect(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                                                          () -> MapParser.parseMap(line));
        assertEquals(
                "The input line for a map should be: C - {number of cases in width} - {number of cases in height}",
                exception.getMessage());
    }

}
