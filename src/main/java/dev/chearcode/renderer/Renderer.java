package dev.chearcode.renderer;

import dev.chearcode.Unit;
import dev.chearcode.board.Board;

public interface Renderer {
    void render(Board<Unit> board);
}
