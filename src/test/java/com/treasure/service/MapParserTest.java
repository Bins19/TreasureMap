package com.treasure.service;

import com.treasure.domain.Adventurer;
import com.treasure.domain.Cell;
import com.treasure.domain.Map;
import com.treasure.domain.MapElementType;
import com.treasure.domain.Mountain;
import com.treasure.domain.Orientation;
import com.treasure.domain.Position;
import com.treasure.domain.Treasure;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.treasure.service.MapParser.MAP_PARSING_ERROR_MESSAGE;
import static com.treasure.service.MapParser.MOUNTAIN_PARSING_ERROR_MESSAGE;
import static com.treasure.service.MapParser.TREASURE_PARSING_ERROR_MESSAGE;
import static org.junit.jupiter.api.Assertions.*;

class MapParserTest {

    MapParser mapParser = new MapParser();

    @Test
    void parseMap_shouldCreateMap_whenInputsAreCorrect() {
        String line = "C - 3 - 4";
        Map map = mapParser.parseMap(line);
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
                                                          () -> mapParser.parseMap(line));
        assertEquals(MAP_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

    @Test
    void parseMountain_shouldCreateMountain_whenInputsAreCorrect() {
        String line = "M - 3 - 4";
        Mountain mountain = mapParser.parseMountain(line);
        assertNotNull(mountain);
        assertEquals(3, mountain.position().x());
        assertEquals(4, mountain.position().y());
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
                () -> mapParser.parseMountain(line));
        assertEquals(MOUNTAIN_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

    @Test
    void parseTreasure_shouldCreateTreasure_whenInputsAreCorrect() {
        String line = "T - 0 - 3 - 2";
        Treasure treasure = mapParser.parseTreasure(line);
        assertNotNull(treasure);
        assertEquals(0, treasure.position().x());
        assertEquals(3, treasure.position().y());
        assertEquals(MapElementType.TREASURE, treasure.getMapElementType());
        assertEquals(2, treasure.getCount());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            " ",
            "T - 0 - F - 2",
            "T - 0 - 4 - 0",
            "T - -4 - -7 - 0",
            "T - 5 - 3.5 - 1",
            "T -   2 - 5 - 2",
            "T , 3 , 4, 3",
            "M - 3 - 4 - 1"
    })
    void parseTreasure_shouldThrowException_whenInputsAreIncorrect(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> mapParser.parseTreasure(line));
        assertEquals(TREASURE_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

    @Test
    void parseAdventurer_shouldCreateAdventurer_whenInputsAreCorrect() {
        String line = "A - Indiana - 1 - 1 - S - AADADA";
        Adventurer adventurer = mapParser.parseAdventurer(line);

        assertNotNull(adventurer);
        assertEquals(1, adventurer.getPosition().x());
        assertEquals(1, adventurer.getPosition().y());
        assertEquals(Orientation.SOUTH, adventurer.getOrientation());
        assertNotNull(adventurer.getMovements());
        assertEquals(6, adventurer.getMovements().size());
        assertEquals("Indiana", adventurer.getName());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            " ",
            "A -  -1 - 2 - N - AAD",
            "A - Lara - -1 - 2 - N - AAD",
            "A - Lara - 1 - -2 - N - AAD",
            "A - Lara - 1 - 2 - X - AAD",
            "A - Lara - 1 - 2 - N - 123",
            "A - Lara - 1 - 2 - N",
            "A , Lara , 1 , 2 , N , AAD",
            "C - 1 - 2 - N - AAD"
    })
    void parseAdventurer_shouldThrowException_whenInputsAreIncorrect(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> mapParser.parseAdventurer(line));
        assertEquals(MapParser.ADVENTURER_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

    @Test
    void parseFile_shouldCreateFullMap_whenFileIsValid() throws URISyntaxException {
        Path filePath = Paths.get(getClass().getClassLoader().getResource("map_test.txt").toURI());

        Map map = mapParser.parseFile(filePath.toString());

        assertNotNull(map);
        assertEquals(3, map.getWidth());
        assertEquals(4, map.getHeight());

        Cell cellMountain = map.getCell(new Position(1, 0));
        assertNotNull(cellMountain);
        assertTrue(cellMountain.getElements().stream()
                .anyMatch(e -> e.getMapElementType() == MapElementType.MOUNTAIN));

        Cell cellTreasure = map.getCell(new Position(0, 3));
        assertTrue(cellTreasure.getElements().stream()
                .anyMatch(e -> e.getMapElementType() == MapElementType.TREASURE
                        && ((Treasure) e).getCount() == 2));

        assertEquals(1, map.getAdventurers().size());
        Adventurer adventurer = map.getAdventurers().getFirst();
        assertEquals(new Position(1, 1), adventurer.getPosition());
        assertEquals(Orientation.SOUTH, adventurer.getOrientation());
        assertEquals(9, adventurer.getMovements().size());
        assertEquals("Lara", adventurer.getName());
    }

}
