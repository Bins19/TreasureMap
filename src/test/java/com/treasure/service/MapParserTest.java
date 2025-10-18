package com.treasure.service;

import com.treasure.domain.Map;
import com.treasure.domain.MapElementType;
import com.treasure.domain.Mountain;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.treasure.service.MapParser.mapParsingErrorMessage;
import static com.treasure.service.MapParser.mountainParsingErrorMessage;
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
            " ",
            "C - 0 - F",
            "C - -4 - -7",
            "C - 5 - 3.5",
            "C -   2 - 5 ",
            "C , 3 , 4",
            "M - 3 - 4",
    })
    void parseMap_shouldThrowException_whenInputsAreIncorrect(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                                                          () -> MapParser.parseMap(line));
        assertEquals(mapParsingErrorMessage, exception.getMessage());
    }

    @Test
    void parseMountain_shouldCreateMountain_whenInputsAreCorrect() {
        String line = "M - 3 - 4";
        Mountain mountain = MapParser.parseMountain(line);
        assertNotNull(mountain);
        assertEquals(3, mountain.getPosition().x());
        assertEquals(4, mountain.getPosition().y());
        assertEquals(MapElementType.MOUNTAIN, mountain.getMapElementType());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            " ",
            "M - 0 - F",
            "M - -4 - -7",
            "M - 5 - 3.5",
            "M -   2 - 5 ",
            "M , 3 , 4",
            "C - 3 - 4"
    })
    void parseMountain_shouldThrowException_whenInputsAreIncorrect(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> MapParser.parseMountain(line));
        assertEquals(mountainParsingErrorMessage, exception.getMessage());
    }

}
