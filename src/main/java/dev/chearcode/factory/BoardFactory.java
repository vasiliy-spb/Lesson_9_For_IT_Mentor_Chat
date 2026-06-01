package dev.chearcode.factory;

import dev.chearcode.Unit;
import dev.chearcode.board.Board;

public interface BoardFactory {
    Board<Unit> create();
}
