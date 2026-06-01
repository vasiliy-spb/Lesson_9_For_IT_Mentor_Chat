package dev.chearcode;

public class PlayerPool {
    private final Player first;
    private final Player second;
    private Player current;

    public PlayerPool(Player first, Player second) {
        this.first = first;
        this.second = second;
        this.current = first;
    }

    public Player getCurrent() {
        return current;
    }

    public Player getOther() {
        if (first.equals(current)) {
            return second;
        }
        return first;
    }

    public void switchCurrent() {
        current = getOther();
    }
}
