package com.treasure.domain;

public record Mountain(Position position) implements MapElement {

    @Override
    public MapElementType getMapElementType() {
        return MapElementType.MOUNTAIN;
    }

}
