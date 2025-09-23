package com.example;

import java.util.List;

public class DefaultStartStrategy implements IStartStrategy {
    private List<Player> players;

    public DefaultStartStrategy(List<Player> players) {
        this.players = players;
    }
    
    @Override
    public void start() {
        System.out.println("Game started with default rules.");
        Cell startCell = new Cell(0, 0, 1);
        for (Player player : players) {
            player.setPosition(startCell);
            System.out.println(player.getName() + " starts at cell " + startCell.getVal());
        }
    }
    
}
