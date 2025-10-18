package com.treasure.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.*;

class AdventurerTest {

    @Test
    void turnLeft() {
        Adventurer adventurer = new Adventurer(
                new Position(1, 1),
                Orientation.SOUTH,
                new ArrayDeque<>(),
                "Lara"
        );

        adventurer.turnLeft();
        assertEquals(Orientation.EAST, adventurer.getOrientation());
    }

    @Test
    void turnRight() {
        Adventurer adventurer = new Adventurer(
                new Position(1, 1),
                Orientation.SOUTH,
                new ArrayDeque<>(),
                "Lara"
        );

        adventurer.turnRight();
        assertEquals(Orientation.WEST, adventurer.getOrientation());
    }


    @Test
    void advance() {
        Map map = new Map(3, 3);
        Adventurer adventurer = new Adventurer(
                new Position(1, 1),
                Orientation.NORTH,
                new ArrayDeque<>(),
                "Lara"
        );

        adventurer.advance(map);
        assertEquals(new Position(1, 0), adventurer.getPosition());

        adventurer.turnRight();
        adventurer.advance(map);
        assertEquals(new Position(2, 0), adventurer.getPosition());

        adventurer.turnRight();
        adventurer.advance(map);
        assertEquals(new Position(2, 1), adventurer.getPosition());

        adventurer.turnRight();
        adventurer.advance(map);
        assertEquals(new Position(1, 1), adventurer.getPosition());
    }

    @Test
    void advance_shouldNotMoveIntoMountain() {
        Map map = new Map(3, 3);
        map.getCell(new Position(1, 0)).getElements().add(new Mountain(new Position(1, 0)));
        Adventurer adventurer = new Adventurer(
                new Position(1, 1),
                Orientation.NORTH,
                new ArrayDeque<>(),
                "Lara"
        );

        adventurer.advance(map);

        assertEquals(new Position(1, 1), adventurer.getPosition());
    }

    @Test
    void advance_shouldPickTreasure_whenSteppingOnTreasureCell() {
        Map map = new Map(3, 3);
        Treasure treasure = new Treasure(new Position(1, 0), 2);
        map.getCell(new Position(1, 0)).getElements().add(treasure);
        Adventurer adventurer = new Adventurer(
                new Position(1, 1),
                Orientation.NORTH,
                new ArrayDeque<>(),
                "Lara"
        );

        adventurer.advance(map);

        assertEquals(1, adventurer.getTreasuresCollected());
        assertEquals(1, treasure.getCount());

        adventurer.advance(map);
        assertEquals(2, adventurer.getTreasuresCollected());
        assertEquals(0, treasure.getCount());
    }

}
