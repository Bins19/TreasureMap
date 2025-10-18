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

}
