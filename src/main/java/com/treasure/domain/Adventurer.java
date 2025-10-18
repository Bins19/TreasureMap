package com.treasure.domain;

import java.util.Queue;

public class Adventurer {

    private Position position;
    private Orientation orientation;
    private Queue<Movement> movements;
    private final String name;

    public Adventurer(Position position, Orientation orientation, Queue<Movement> movements, String name) {
        this.position = position;
        this.orientation = orientation;
        this.movements = movements;
        this.name = name;
    }

    public Position getPosition() {
        return position;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public Queue<Movement> getMovements() {
        return movements;
    }

    public String getName() {
        return name;
    }

    public void turnLeft() {
        orientation = switch (orientation) {
            case NORTH -> Orientation.WEST;
            case WEST -> Orientation.SOUTH;
            case SOUTH -> Orientation.EAST;
            case EAST -> Orientation.NORTH;
        };
    }

    public void turnRight() {
        orientation = switch (orientation) {
            case NORTH -> Orientation.EAST;
            case EAST -> Orientation.SOUTH;
            case SOUTH -> Orientation.WEST;
            case WEST -> Orientation.NORTH;
        };
    }

    public void advance(Map map) {}

}
