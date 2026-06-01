package dev.chearcode;

import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;
import dev.chearcode.dialog.CoordinatesDialog;
import dev.chearcode.dialog.Dialog;
import dev.chearcode.dialog.EnterDialog;
import dev.chearcode.renderer.Renderer;

public class Game {
    private final PlayerPool playerPool;
    private final Renderer currentRenderer;
    private final Renderer opponentRenderer;
    private final Dialog<Coordinates> coordinatesDialogDialog;
    private final Dialog<String> enterDialog;
    private final Shooter shooter;

    public Game(PlayerPool playerPool, Renderer currentRenderer, Renderer opponentRenderer) {
        this.playerPool = playerPool;
        this.currentRenderer = currentRenderer;
        this.opponentRenderer = opponentRenderer;
        this.coordinatesDialogDialog = new CoordinatesDialog("Сделайте выстрел: ", "Неправильный ввод.");
        this.enterDialog = new EnterDialog("Для продолжения введите Enter...");
        this.shooter = new Shooter();
    }

    public void start() {
        System.out.println("ЭТО У НАС МОРСКОЙ БОЙ!!!");
        while (true) {
            Player current = playerPool.getCurrent();
            Player opponent = playerPool.getOther();

            System.out.println(current.getName() + ", ваша карта: ");
            currentRenderer.render(current.getBoard());
            System.out.println("Карта оппонента: ");
            opponentRenderer.render(opponent.getBoard());

            if (SinkChecker.check(opponent.getBoard())) {
                System.out.println("Победил: " + current.getName());
                break;
            }

            System.out.print(current.getName() + ", ");
            Coordinates shotCoordinates = inputCoordinates(opponent.getBoard());
            Shooter.Result result = shooter.shot(opponent.getBoard(), shotCoordinates);
            printShootResult(result);


            if (result == Shooter.Result.MISS) {
                playerPool.switchCurrent();
            }

            enterDialog.input();

        }
    }

    private void printShootResult(Shooter.Result result) {
        String message = switch (result) {
            case MISS -> "Промазал";
            case HIT -> "Попал";
            case SUNK -> "УБИЛ!";
        };
        System.out.println(message);
        System.out.println();
    }

    public Coordinates inputCoordinates(Board<Unit> board) {
        while (true) {
            Coordinates coordinates = coordinatesDialogDialog.input();
            if (!board.isWithIn(coordinates)) {
                System.out.println("Координаты нет на доске.");
            } else if (!board.isEmpty(coordinates) && board.get(coordinates) != Unit.NORMAL_SHIP) {
                System.out.println("Сюда уже стреляли.");
            } else {
                return coordinates;
            }
        }
    }
}
