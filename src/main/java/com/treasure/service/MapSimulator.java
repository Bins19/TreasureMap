package com.treasure.service;

import com.treasure.domain.Adventurer;
import com.treasure.domain.Map;
import com.treasure.domain.Movement;

public class MapSimulator {

    public void run(Map map) {
        boolean anyMovesLeft;
        do {
            anyMovesLeft = false;
            for (Adventurer adventurer : map.getAdventurers()) {
                if (!adventurer.getMovements().isEmpty()) {
                    Movement move = adventurer.getMovements().poll();
                    switch (move) {
                        case LEFT -> adventurer.turnLeft();
                        case RIGHT -> adventurer.turnRight();
                        case ADVANCE -> adventurer.advance(map);
                    }
                    anyMovesLeft = true;
                }
            }
        } while (anyMovesLeft);
    }

}
