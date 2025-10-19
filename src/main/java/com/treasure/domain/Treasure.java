package com.treasure.domain;

public class Treasure implements MapElement {

    private final Position position;
    private int count;

    public Treasure(Position position, int count) {
        this.position = position;
        this.count = count;
    }

    @Override
    public Position position() {
        return position;
    }

    @Override
    public MapElementType getMapElementType() {
        return MapElementType.TREASURE;
    }

    public int getCount() {
        return count;
    }

    public void treasureCollected() {
        if(this.count > 0) {
            this.count--;
        }
    }

}
