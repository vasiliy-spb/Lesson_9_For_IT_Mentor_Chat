package dev.chearcode.factory;

import dev.chearcode.Unit;
import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;
import dev.chearcode.board.UnitBoard;

public class SecondBoardFactory implements BoardFactory{
    @Override
    public Board<Unit> create() {
        UnitBoard unitBoard = new UnitBoard();

        put(unitBoard, Direction.HORIZONTAL, new Coordinates(3, 3), 1);
        put(unitBoard, Direction.HORIZONTAL, new Coordinates(6, 7), 1);
        put(unitBoard, Direction.VERTICAL, new Coordinates(7, 3), 2);
        put(unitBoard, Direction.HORIZONTAL, new Coordinates(8, 8), 1);

        return unitBoard;
    }

    private void put(Board<Unit> board, Direction direction, Coordinates start, int length) {
        // todo: добавить проверку, что корабли не соприкасаются

        int row = start.row();
        int column = start.column();
        for (int i = 0; i < length; i++) {
            Coordinates current = new Coordinates(row, column);
            if (!board.isEmpty(current)) {
                throw new IllegalArgumentException("Coordinates are busy: " + current);
            }
            board.put(Unit.NORMAL_SHIP, current);
            if (direction == Direction.HORIZONTAL) {
                column++;
            } else {
                row++;
            }
        }
    }

    private enum Direction {
        HORIZONTAL,
        VERTICAL;
    }
}
