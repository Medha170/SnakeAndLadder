package com.example;

import java.util.UUID;

public abstract class Player {
    private final String id;
    private final String name;
    private Cell currentPosition;

    public Player(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.currentPosition = null;
    }

    public abstract void makeMove(Board board, Dice dice);

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Cell getCurrentPosition() {
        return currentPosition;
    }

    public void setPosition(Cell newCell) {
        this.currentPosition = newCell;
    }

    @Override
    public String toString() {
        int positionValue = (currentPosition != null) ? currentPosition.getVal() : 0;
        return name + " is at position " + positionValue;
    }
}
