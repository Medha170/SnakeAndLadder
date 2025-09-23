package com.example;

import java.util.List;

public class Game {
    private final Board board;
    private final Dice dice;
    private final List<Player> players;
    private final IStartStrategy startStrategy;
    private final IEndStrategy endStrategy;
    private int currentTurnIndex = 0;

    Game(GameBuilder gameBuilder) {
        this.board = gameBuilder.board;
        this.dice = gameBuilder.dice;
        this.players = gameBuilder.players;
        this.startStrategy = gameBuilder.startStrategy;
        this.endStrategy = gameBuilder.endStrategy;
    }

    public static GameBuilder builder() {
        return new GameBuilder();
    }

    public void start() {
        startStrategy.start();
    }

    public Player checkEnd() {
        return endStrategy.end();
    }

    // public Player turn() {
    //     Player current = players.get(currentTurnIndex);
    //     currentTurnIndex = (currentTurnIndex + 1) % players.size();
    //     return current;
    // }

    public void advanceTurn() {
        currentTurnIndex = (currentTurnIndex + 1) % players.size();
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Board getBoard() {
        return board;
    }

    public Dice getDice() {
        return dice;
    }

    public int getCurrentTurnIndex() {
        return currentTurnIndex;
    }

    public Player getCurrentPlayer() {
        return players.get(currentTurnIndex);
    }

    public IStartStrategy getStartStrategy() {
        return startStrategy;
    }

    public IEndStrategy getEndStrategy() {
        return endStrategy;
    }


    public static final class GameBuilder {
        private Board board;
        private Dice dice;
        private List<Player> players;
        private IStartStrategy startStrategy;
        private IEndStrategy endStrategy;

        public GameBuilder withBoard(Board board) {
            this.board = board;
            return this;
        }

        public GameBuilder withDice(Dice dice) {
            this.dice = dice;
            return this;
        }

        public GameBuilder withPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public GameBuilder withStartStrategy(IStartStrategy startStrategy) {
            this.startStrategy = startStrategy;
            return this;
        }

        public GameBuilder withEndStrategy(IEndStrategy endStrategy) {
            this.endStrategy = endStrategy;
            return this;
        }

        public Game build() {
            return new Game(this);
        }
    }

}
