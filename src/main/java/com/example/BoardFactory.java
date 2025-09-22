package com.example;

import com.example.util.BoardEntityPlacer;

public class BoardFactory {
    private static final int MIN_DIMENSIONS = 10;

    public static Board createBoard(DifficultyLevel difficultyLevel, int dimensions) {
        if (dimensions < MIN_DIMENSIONS) {
            throw new IllegalArgumentException("Board dimensions must be at least " + MIN_DIMENSIONS + "x" + MIN_DIMENSIONS + ".");
        }

        Board board = new Board(dimensions);
        int boardSize = board.getSize();
        int numSnakes;
        int numLadders;

        int totalEntities = boardSize / 5; 

        switch (difficultyLevel) {
            case HARD:
                numSnakes = (int) (totalEntities * 0.75);
                numLadders = totalEntities - numSnakes;
                break;
            case MEDIUM:
                numSnakes = totalEntities / 2;
                numLadders = totalEntities / 2;
                break;
            case EASY:
            default:
                numLadders = (int) (totalEntities * 0.75);
                numSnakes = totalEntities - numLadders;
                break;
        }
        
        BoardEntityPlacer.placeEntities(board, numSnakes, numLadders);

        return board;
    }
}
