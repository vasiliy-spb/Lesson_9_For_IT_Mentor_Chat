package dev.chearcode;

import dev.chearcode.board.Board;

public class Player {
    private final String name;
    private final Board<Unit> board;

    public Player(String name, Board<Unit> board) {
        this.name = name;
        this.board = board;
    }

    public String getName() {
        return name;
    }

    public Board<Unit> getBoard() {
        return board;
    }
}
