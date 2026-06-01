package dev.chearcode.renderer;

import dev.chearcode.Unit;
import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;

public class ConsoleRenderer implements Renderer {

    protected static final String SPICE = "\u200A";

    protected static final String EMPTY_SPRITE = "⬛";
    protected static final String MISS_SPRITE = "🔸";
    protected static final String HIT_SHIP_SPRITE = "🟥";
    protected static final String NORMAL_SHIP_SPRITE = "🟩";

    @Override
    public void render(Board<Unit> board) {
        int height = board.getHeight();
        int width = board.getWidth();

        printHeader(width);

        for (int row = 0; row < height; row++) {
            System.out.printf("%2d ", (row + 1));
            for (int column = 0; column < width; column++) {
                Coordinates current = new Coordinates(row, column);
                if (board.isEmpty(current)) {
                    System.out.print(EMPTY_SPRITE);
                    continue;
                }
                Unit unit = board.get(current);
                String sprite = toSprite(unit);
                System.out.print(sprite);
            }
            System.out.println();
        }
    }

    private void printHeader(int width) {
        System.out.print("   ");
        for (int column = 0; column < width; column++) {
            char letter = (char) ('A' + column);
            System.out.print(" " + letter);
        }
        System.out.println();
    }

    private void printTopTitle(Board<Unit> board) {
        char columnAddress = 'A';
        System.out.print(" " + SPICE + SPICE);
        for (int i = 0; i < board.getWidth(); i++) {
            System.out.print(columnAddress + " " + SPICE);
            columnAddress++;
        }
        System.out.println();
    }

    protected String toSprite(Unit unit) {
        return switch (unit) {
            case MISS -> MISS_SPRITE;
            case NORMAL_SHIP -> NORMAL_SHIP_SPRITE;
            case HIT_SHIP -> HIT_SHIP_SPRITE;
        };
    }
}
