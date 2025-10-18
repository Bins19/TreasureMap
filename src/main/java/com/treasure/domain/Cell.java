package com.treasure.domain;

import java.util.ArrayList;
import java.util.List;

public class Cell {

    private final Position position;
    private final List<MapElement> elements;

    public Cell(Position position) {
        this.position = position;
        this.elements = new ArrayList<>();
    }

    public Position getPosition() {
        return position;
    }

    public List<MapElement> getElements() {
        return elements;
    }

}
