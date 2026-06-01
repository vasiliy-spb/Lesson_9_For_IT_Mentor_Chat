package dev.chearcode.board;

import dev.chearcode.Unit;

public class UnitBoard extends Board<Unit> {

    private static final int SIZE = 10;

    public UnitBoard() {
        super(SIZE, SIZE);
    }

    @Override
    public Coordinates getCoordinates(Unit value) {
        throw new UnsupportedOperationException("Method not allowed.");
    }
}
