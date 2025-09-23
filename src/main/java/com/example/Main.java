package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Board board = BoardFactory.createBoard(DifficultyLevel.MEDIUM, 10);

        // create dice
        Dice dice = Dice.getInstance();

        // create players
        Player p1 = new Human( "Alice");
        Player p2 = new Bot( "Bot 1");
        List<Player> players = List.of(p1, p2);

        // create strategies
        IStartStrategy startStrategy = new DefaultStartStrategy(players);
        IEndStrategy endStrategy = new DefaultEndStrategy(players, board);

        // build game
        Game game = Game.builder()
                .withBoard(board)
                .withDice(dice)
                .withPlayers(players)
                .withStartStrategy(startStrategy)
                .withEndStrategy(endStrategy)
                .build();

        // start game
        game.start();

        // play until someone wins
        Player winner = null;
        while (winner == null) {
            // 1. Get the player whose turn it is
            Player currentPlayer = game.getCurrentPlayer();
            System.out.println("It's " + currentPlayer.getName() + "'s turn.");

            // 2. The player makes a move
            currentPlayer.makeMove(board, dice); 

            // 3. Check if the game has ended
            winner = game.checkEnd();

            // 4. If no winner, advance to the next player's turn
            if (winner == null) {
                game.advanceTurn();
            }
        }

        System.out.println("🎉 Winner is " + winner.getName());
    }
}