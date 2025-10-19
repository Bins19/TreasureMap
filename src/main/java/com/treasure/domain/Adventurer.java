package com.treasure.domain;

import java.util.Queue;

public class Adventurer {

    private Position position;
    private Orientation orientation;
    private Queue<Movement> movements;
    private final String name;
    private int treasuresCollected;

    public Adventurer(Position position, Orientation orientation, Queue<Movement> movements, String name) {
        this.position = position;
        this.orientation = orientation;
        this.movements = movements;
        this.name = name;
        this.treasuresCollected = 0;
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

    public int getTreasuresCollected() {
        return treasuresCollected;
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

    public void advance(Map map) {
        Position next = switch (orientation) {
            case NORTH -> new Position(position.x(), position.y() - 1);
            case SOUTH -> new Position(position.x(), position.y() + 1);
            case EAST -> new Position(position.x() + 1, position.y());
            case WEST -> new Position(position.x() - 1, position.y());
        };

        if (next.x() >= 0 && next.x() < map.getWidth()
                && next.y() >= 0 && next.y() < map.getHeight()) {

            Cell nextCell = map.getCell(next);

            boolean hasMountain = nextCell.getElements().stream()
                    .anyMatch(e -> e.getMapElementType() == MapElementType.MOUNTAIN);

            boolean occupiedByAdventurer = map.getAdventurers().stream()
                    .anyMatch(a -> a != this && a.getPosition().equals(next));

            if (!hasMountain && !occupiedByAdventurer) {
                position = next;
            }
        }

        Cell currentCell = map.getCell(position);
        currentCell.getElements().stream()
            .filter(e -> e.getMapElementType() == MapElementType.TREASURE)
            .map(e -> (Treasure) e)
            .filter(t -> t.getCount() > 0)
            .findFirst()
            .ifPresent(t -> {
                t.treasureCollected();
                treasuresCollected++;
            });
    }

}
