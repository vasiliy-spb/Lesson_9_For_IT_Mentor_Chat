package dev.chearcode;

import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;
import dev.chearcode.util.BoardUtil;

import java.util.*;

public class Shooter {

    private static final List<Coordinates> SHIFT_COORDINATES = List.of(
            new Coordinates(0, 1),
            new Coordinates(0, -1),
            new Coordinates(1, 0),
            new Coordinates(-1, 0)
    );

    public Result shot(Board<Unit> board, Coordinates coordinates) {
        if (!board.isEmpty(coordinates)) {
            Unit unit = board.get(coordinates);
            if (unit == Unit.MISS || unit == Unit.HIT_SHIP) {
                throw new IllegalArgumentException("Incorrect shot: " + coordinates);
            }

            board.put(Unit.HIT_SHIP, coordinates);
            if (isDestroyed(board, coordinates)) {
                sunk(board, coordinates);
                return Result.SUNK;
            }
            return Result.HIT;
        }

        board.put(Unit.MISS, coordinates);
        return Result.MISS;
    }

    private void sunk(Board<Unit> board, Coordinates coordinates) {
        Queue<Coordinates> queue = new ArrayDeque<>();
        queue.offer(coordinates);
        Set<Coordinates> visited = new HashSet<>();
        while (!queue.isEmpty()) {
            Coordinates start = queue.poll();
            visited.add(start);

            List<Coordinates> adjacentCoordinates = BoardUtil.getAdjacentCoordinates(board, start);
            for (Coordinates adjacentCoordinate : adjacentCoordinates) {
                if (board.isEmpty(adjacentCoordinate)) {
                    board.put(Unit.MISS, adjacentCoordinate);
                }
            }

            for (Coordinates shift : SHIFT_COORDINATES) {
                Coordinates current = new Coordinates(start.row() + shift.row(), start.column() + shift.column());
                if (!board.isWithIn(current)) {
                    continue;
                }
                if (board.isEmpty(current)) {
                    continue;
                }
                if (board.get(current) == Unit.HIT_SHIP) {
                    if (!visited.contains(current)) {
                        queue.offer(current);
                    }
                }
            }
        }
    }

    public boolean isDestroyed(Board<Unit> board, Coordinates coordinates) {
        Queue<Coordinates> queue = new ArrayDeque<>();
        queue.offer(coordinates);
        Set<Coordinates> visited = new HashSet<>();
        while (!queue.isEmpty()) {
            Coordinates start = queue.poll();
            visited.add(start);
            for (Coordinates shift : SHIFT_COORDINATES) {
                Coordinates current = new Coordinates(start.row() + shift.row(), start.column() + shift.column());
                if (!board.isWithIn(current)) {
                    continue;
                }
                if (board.isEmpty(current)) {
                    continue;
                }
                if (board.get(current) == Unit.NORMAL_SHIP) {
                    return false;
                }
                if (board.get(current) == Unit.HIT_SHIP) {
                    if (!visited.contains(current)) {
                        queue.offer(current);
                    }
                }
            }
        }
        return true;
    }

    public enum Result {
        MISS,
        HIT,
        SUNK;
    }
}
