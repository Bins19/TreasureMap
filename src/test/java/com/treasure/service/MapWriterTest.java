package com.treasure.service;

import com.treasure.domain.Adventurer;
import com.treasure.domain.Map;
import com.treasure.domain.Mountain;
import com.treasure.domain.Orientation;
import com.treasure.domain.Position;
import com.treasure.domain.Treasure;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MapWriterTest {

    @Test
    void generateLines() {
        Map map = new Map(3, 3);
        Mountain mountain1 = new Mountain(new Position(1, 0));
        Mountain mountain2 = new Mountain(new Position(2, 1));
        map.getCell(mountain1.position()).getElements().add(mountain1);
        map.getCell(mountain2.position()).getElements().add(mountain2);
        Treasure treasure1 = new Treasure(new Position(0, 0), 2);
        Treasure treasure2 = new Treasure(new Position(1, 2), 0);
        map.getCell(treasure1.position()).getElements().add(treasure1);
        map.getCell(treasure2.position()).getElements().add(treasure2);
        Adventurer adventurer1 = new Adventurer(new Position(0, 1), Orientation.SOUTH, new ArrayDeque<>(), "Alice");
        adventurer1.advance(map);
        adventurer1.advance(map);
        map.getAdventurers().add(adventurer1);

        MapWriter writer = new MapWriter();
        List<String> lines = writer.generateLines(map);

        assertEquals(5, lines.size());
        assertEquals("C - 3 - 3", lines.get(0));
        assertTrue(lines.contains("M - 1 - 0"));
        assertTrue(lines.contains("M - 2 - 1"));
        assertTrue(lines.contains("T - 0 - 0 - 2"));
        assertFalse(lines.stream().anyMatch(l -> l.contains("T - 1 - 2")));
        assertTrue(lines.contains("A - Alice - " + adventurer1.getPosition().x() + " - " +
                adventurer1.getPosition().y() + " - " + adventurer1.getOrientation() + " - " + adventurer1.getTreasuresCollected()));
    }

}