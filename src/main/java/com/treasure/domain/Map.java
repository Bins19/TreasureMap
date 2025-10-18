package com.treasure.domain;

import java.util.List;

public class Map {

    private final int width;
    private final int height;
    private List<Cell> cells;

    public Map(int width, int height, List<Cell> cells) {
        this.width = width;
        this.height = height;
        this.cells = cells;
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

}
