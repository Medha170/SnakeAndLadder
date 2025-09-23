package com.example.util;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import com.example.Board;
import com.example.Ladder;
import com.example.Snake;

public class BoardEntityPlacer {
    public static void placeEntities(Board board, int numSnakes, int numLadders) {
        int dimensions = board.getDimensions();
        int boardSize = board.getSize();

        Set<Integer> occupiedPositions = new HashSet<>();
        occupiedPositions.add(1); 
        occupiedPositions.add(boardSize); 

        // Corrected Snake Placement
        for (int i = 0; i < numSnakes; i++) {
            int head = 0, tail = 0;
            
            // This loop now ensures the generated positions are valid BEFORE trying to use them.
            while (true) {
                // A snake's head must be high enough to allow for a tail.
                head = ThreadLocalRandom.current().nextInt(dimensions + 1, boardSize);
                
                // The tail must be at least half the board's dimension away from the head.
                tail = ThreadLocalRandom.current().nextInt(1, head - dimensions);

                if (!occupiedPositions.contains(head) && !occupiedPositions.contains(tail)) {
                    occupiedPositions.add(head);
                    occupiedPositions.add(tail);
                    board.addEntity(new Snake(
                        board.createCellFromValue(head),
                        board.createCellFromValue(tail)));
                    break; // Exit the loop once a valid spot is found
                }
            }
        }

        // Corrected Ladder Placement
        for (int i = 0; i < numLadders; i++) {
            int bottom = 0, top = 0;
            
            while (true) {
                // A ladder's bottom can't be in the top rows.
                bottom = ThreadLocalRandom.current().nextInt(2, boardSize - dimensions);

                // The top must be at least half the board's dimension away from the bottom.
                top = ThreadLocalRandom.current().nextInt(bottom + dimensions, boardSize);
                
                if (!occupiedPositions.contains(bottom) && !occupiedPositions.contains(top)) {
                    occupiedPositions.add(bottom);
                    occupiedPositions.add(top);
                    board.addEntity(new Ladder(
                        board.createCellFromValue(bottom),
                        board.createCellFromValue(top)));
                    break; // Exit the loop once a valid spot is found
                }
            }
        }
    }
}