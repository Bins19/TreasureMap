package com.treasure.domain;

public class Mountain implements MapElement {

    private final Position position;

    public Mountain(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public MapElementType getMapElementType() {
        return MapElementType.MOUNTAIN;
    }

}
