package dev.chearcode.util;

import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;

import java.util.*;

public class BoardUtil {
    private static final List<Coordinates> SHIFT_COORDINATES = List.of(
            new Coordinates(0, 1),
            new Coordinates(0, -1),
            new Coordinates(1, 0),
            new Coordinates(-1, 0),
            new Coordinates(1, 1),
            new Coordinates(1, -1),
            new Coordinates(-1, 1),
            new Coordinates(-1, -1)
    );

    public static <T> List<Coordinates> getAdjacentCoordinates(Board<T> board, Coordinates start) {
        List<Coordinates> result = new ArrayList<>();
        for (Coordinates shift : SHIFT_COORDINATES) {
            Coordinates current = new Coordinates(start.row() + shift.row(), start.column() + shift.column());
            if (board.isWithIn(current)) {
                result.add(current);
            }
        }
        return result;
    }
}
