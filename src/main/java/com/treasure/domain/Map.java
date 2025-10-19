package com.treasure.domain;

import java.util.ArrayList;
import java.util.List;

public class Map {

    private final int width;
    private final int height;
    private final List<Cell> cells;
    private final List<Adventurer> adventurers;

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells.add(new Cell(new Position(x, y)));
            }
        }
        this.adventurers = new ArrayList<>();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Cell> getCells() {
        return cells;
    }

    public List<Adventurer> getAdventurers() {
        return adventurers;
    }

    public Cell getCell(Position position) {
        return cells.stream()
                    .filter(cell -> cell.getPosition().equals(position))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(
                            String.format("No cell found at position(%d, %d)", position.x(), position.y())
                    ));
    }

    public boolean hasAdventurer(String adventurerName, Position position) {
        return this.adventurers.stream()
                               .anyMatch(adventurer -> !adventurerName.equals(adventurer.getName()) &&
                                         adventurer.getPosition().equals(position));
    }

}
