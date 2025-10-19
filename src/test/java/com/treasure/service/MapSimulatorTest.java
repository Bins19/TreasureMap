package com.treasure.service;

import com.treasure.domain.Adventurer;
import com.treasure.domain.Map;
import com.treasure.domain.Mountain;
import com.treasure.domain.Movement;
import com.treasure.domain.Orientation;
import com.treasure.domain.Position;
import com.treasure.domain.Treasure;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.*;

class MapSimulatorTest {

    @Test
    void run() {
        Map map = new Map(3, 3);
        Treasure treasure1 = new Treasure(new Position(1, 0), 2);
        Treasure treasure2 = new Treasure(new Position(0, 2), 1);
        map.getCell(treasure1.position()).getElements().add(treasure1);
        map.getCell(treasure2.position()).getElements().add(treasure2);
        Mountain mountain1 = new Mountain(new Position(1, 1));
        Mountain mountain2 = new Mountain(new Position(2, 1));
        map.getCell(mountain1.position()).getElements().add(mountain1);
        map.getCell(mountain2.position()).getElements().add(mountain2);
        Adventurer adventurer1 = new Adventurer(
                new Position(0, 0),
                Orientation.EAST,
                new ArrayDeque<>(java.util.List.of(
                        Movement.ADVANCE, Movement.ADVANCE, Movement.RIGHT, Movement.ADVANCE
                )),
                "Alice"
        );
        Adventurer adventurer2 = new Adventurer(
                new Position(2, 2),
                Orientation.WEST,
                new ArrayDeque<>(java.util.List.of(
                        Movement.ADVANCE, Movement.ADVANCE, Movement.LEFT, Movement.ADVANCE
                )),
                "Bob"
        );
        map.getAdventurers().add(adventurer1);
        map.getAdventurers().add(adventurer2);

        MapSimulator simulator = new MapSimulator();
        simulator.run(map);

        assertEquals(new Position(2, 0), adventurer1.getPosition());
        assertEquals(new Position(0, 2), adventurer2.getPosition());
        assertEquals(1, adventurer1.getTreasuresCollected());
        assertEquals(1, adventurer2.getTreasuresCollected());
        assertEquals(1, treasure1.getCount());
        assertEquals(0, treasure2.getCount());
    }

}
