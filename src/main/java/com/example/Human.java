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
            nextPosition = board.getSize();
        }

        nextPosition = board.getEntity(nextPosition).isPresent() ? board.getEntity(nextPosition).get().getDestPt().getVal() : nextPosition;
        int nextRow = nextPosition / board.getDimensions();
        int nextCol = nextPosition % board.getDimensions();
        if (nextRow % 2 != 0) {
            nextCol = board.getDimensions() - 1 - nextCol;
        }

        this.setPosition(new Cell(nextRow, nextCol, nextPosition));
        System.out.println(this.getName() + " rolled a " + move + " and moved to position " + nextPosition);
    }
     
}
