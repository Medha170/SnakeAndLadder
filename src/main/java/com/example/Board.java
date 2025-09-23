package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Board {
    private final int size;
    private final int dimensions;
    private final Map<Integer, BoardEntity> entities;

    Board(int n){
        this.dimensions = n;
        this.size = n * n;
        this.entities = new HashMap<>();
    }

    public void addEntity(BoardEntity entity){
        entities.put(entity.getSourcePt().getVal(), entity);
    }

    public Optional<BoardEntity> getEntity(int cellValue) {
        return Optional.ofNullable(entities.get(cellValue));
    }

    public int getDimensions() {
        return dimensions;
    }

    public int getSize() {
        return size;
    }

    // Add this public method to Board.java
    public Cell createCellFromValue(int val) {
        int adjustedVal = val - 1;
        int row = dimensions - 1 - (adjustedVal / dimensions);
        int col = (adjustedVal % dimensions);

        // Corrected logic for reversing columns on the correct rows
        int rowFromBottom = adjustedVal / dimensions;
        if (rowFromBottom % 2 != 0) {
            col = dimensions - 1 - col;
        }

        return new Cell(row, col, val);
    }
}
