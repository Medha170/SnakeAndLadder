package com.example;

import java.util.List;

public class DefaultEndStrategy implements IEndStrategy{
    private List<Player> players;
    private Board board;

    public DefaultEndStrategy(List<Player> players, Board board) {
        this.players = players;
        this.board = board;
    }

    @Override
    public Player end() {
        int winningCell = board.getSize();
        for (Player player : players) {
            if (player.getCurrentPosition().getVal() == winningCell) {
                return player;
            }
        }
        return null;
    }
    
}
