package com.example;

public class Human extends Player{
    public Human(String name) {
        super(name);
    }
    
    @Override
    public void makeMove(Board board, Dice dice) {
        int move = dice.roll();
        int currentPosition = this.getCurrentPosition().getVal();
        int nextPosition = currentPosition + move;
        if (nextPosition > board.getSize()) {
            nextPosition = board.getSize(); // Player cannot move beyond the last cell
        }

        // Check for a snake or ladder
        if (board.getEntity(nextPosition).isPresent()) {
            BoardEntity entity = board.getEntity(nextPosition).get();
            System.out.println(entity.getEncounterMessage()); // Add encounter message!
            nextPosition = entity.getDestPt().getVal();
        }

        // Use the corrected, centralized method from the Board class
        this.setPosition(board.createCellFromValue(nextPosition));
        
        System.out.println(this.getName() + " rolled a " + move + " and moved to position " + nextPosition);
    }
     
}
