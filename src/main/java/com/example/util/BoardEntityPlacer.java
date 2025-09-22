package com.example.util;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import com.example.Board;
import com.example.Cell;
import com.example.Ladder;
import com.example.Snake;

public class BoardEntityPlacer {
    public static void placeEntities(Board board, int numSnakes, int numLadders) {
        int dimensions = board.getDimensions();
        int boardSize = board.getSize();

        Set<Integer> occupiedPositions = new HashSet<>();
        occupiedPositions.add(1); 
        occupiedPositions.add(boardSize); 

        for (int i = 0; i < numSnakes; i++) {
            int head = 0, tail = 0;
            boolean found = false;

            while (!found) {
                head = ThreadLocalRandom.current().nextInt(2, boardSize);
                tail = ThreadLocalRandom.current().nextInt(1, head - dimensions / 2);

                if (head > tail && !occupiedPositions.contains(head) && !occupiedPositions.contains(tail)) {
                    found = true;
                }
            }

            occupiedPositions.add(head);
            occupiedPositions.add(tail);
            board.addEntity(new Snake(
                createCellFromValue(head, dimensions),
                createCellFromValue(tail, dimensions)));
        }

        for (int i = 0; i < numLadders; i++) {
            int bottom = 0, top = 0;
            boolean found = false;

            while (!found) {
                bottom = ThreadLocalRandom.current().nextInt(2, boardSize);
                top = ThreadLocalRandom.current().nextInt(bottom + dimensions / 2, boardSize);

                if (bottom < top && !occupiedPositions.contains(bottom) && !occupiedPositions.contains(top)) {
                    found = true;
                }
            }

            occupiedPositions.add(bottom);
            occupiedPositions.add(top);
            board.addEntity(new Ladder(
                createCellFromValue(bottom, dimensions),
                createCellFromValue(top, dimensions)));
        }

    }

    private static Cell createCellFromValue(int val, int dimensions) {
        int adjustedVal = val - 1;
        int row = dimensions - 1 - (adjustedVal / dimensions);
        int col = (adjustedVal % dimensions);

        if ((dimensions % 2 == 0 && row % 2 != 0) || (dimensions % 2 != 0 && row % 2 == 0)) {
            col = dimensions - 1 - col;
        }

        return new Cell(row, col, val);
    }
}
