package com.treasure.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public boolean hasMountain() {
        return this.elements.stream().anyMatch(e -> e.getMapElementType() == MapElementType.MOUNTAIN);
    }

    public Optional<Treasure> getTreasure() {
        return this.elements.stream()
                            .filter(elt -> MapElementType.TREASURE == elt.getMapElementType())
                            .map(elt -> (Treasure) elt)
                            .filter(treasure -> treasure.getCount() > 0)
                            .findFirst();
    }

}
