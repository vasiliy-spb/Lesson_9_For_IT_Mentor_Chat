package dev.chearcode;

import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;

public class SinkChecker {
    public static boolean check(Board<Unit> board) {
        int height = board.getHeight();
        int width = board.getWidth();
        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                Coordinates coordinates = new Coordinates(row, column);
                if (!board.isEmpty(coordinates) && board.get(coordinates) == Unit.NORMAL_SHIP) {
                    return false;
                }
            }
        }
        return true;
    }
}
