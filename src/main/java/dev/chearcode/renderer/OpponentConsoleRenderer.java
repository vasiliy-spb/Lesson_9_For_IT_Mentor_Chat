package dev.chearcode.renderer;

import dev.chearcode.Unit;

public class OpponentConsoleRenderer extends ConsoleRenderer {
    @Override
    protected String toSprite(Unit unit) {
        if (unit == Unit.NORMAL_SHIP) {
            return EMPTY_SPRITE;
        }
        return super.toSprite(unit);
    }
}
