package dev.chearcode;

import dev.chearcode.board.Board;
import dev.chearcode.board.Coordinates;
import dev.chearcode.dialog.CoordinatesDialog;
import dev.chearcode.dialog.Dialog;
import dev.chearcode.factory.BoardFactory;
import dev.chearcode.factory.SecondBoardFactory;
import dev.chearcode.factory.SimpleBoardFactory;
import dev.chearcode.renderer.ConsoleRenderer;
import dev.chearcode.renderer.OpponentConsoleRenderer;
import dev.chearcode.renderer.Renderer;

public class Main {
    public static void main(String[] args) {

        BoardFactory firstBoardFactory = new SimpleBoardFactory();
        Player first = new Player("Игрок 1", firstBoardFactory.create());

        BoardFactory secondBoardFactory = new SecondBoardFactory();
        Player second = new Player("Игрок 2", secondBoardFactory.create());

        PlayerPool playerPool = new PlayerPool(first, second);
        Renderer currentRenderer = new ConsoleRenderer();
        Renderer opponentConsoleRenderer = new OpponentConsoleRenderer();
        Game game = new Game(playerPool, currentRenderer, opponentConsoleRenderer);


        game.start();


//        Board<Unit> unitBoard = new SimpleBoardFactory().create();
//        Renderer renderer = new ConsoleRenderer();
//        renderer.render(unitBoard);
//
//        Shooter shooter = new Shooter();
//
////        shooter.shot(unitBoard, new Coordinates(1, 1));
////        renderer.render(unitBoard);
////        shooter.shot(unitBoard, new Coordinates(3, 8));
////        renderer.render(unitBoard);
////        System.out.println(shooter.isDestroyed(unitBoard, new Coordinates(3, 8))); // false
////        shooter.shot(unitBoard, new Coordinates(2, 8));
////        renderer.render(unitBoard);
////        shooter.shot(unitBoard, new Coordinates(8, 8));
////        renderer.render(unitBoard);
////        System.out.println(shooter.isDestroyed(unitBoard, new Coordinates(8, 8))); // true
////
////        shooter.shot(unitBoard, new Coordinates(7, 3));
////        renderer.render(unitBoard);
////        System.out.println(shooter.isDestroyed(unitBoard, new Coordinates(7, 3))); // false
////
////        shooter.shot(unitBoard, new Coordinates(8, 3));
////        renderer.render(unitBoard);
////        System.out.println(shooter.isDestroyed(unitBoard, new Coordinates(7, 3))); // true
////        System.out.println(shooter.isDestroyed(unitBoard, new Coordinates(8, 3))); // true
//
//
//        while (true) {
//            Coordinates coordinates = inputCoordinates(unitBoard);
//            shooter.shot(unitBoard, coordinates);
//            renderer.render(unitBoard);
//        }

    }

    public static Coordinates inputCoordinates(Board<Unit> board) {
        Dialog<Coordinates> dialog = new CoordinatesDialog("Введите адрес: ", "Неправильный ввод.");
        while (true) {
            Coordinates coordinates = dialog.input();
            if (!board.isWithIn(coordinates)) {
                System.out.println("Координаты нет на доске.");
            } else if (!board.isEmpty(coordinates) && board.get(coordinates) != Unit.NORMAL_SHIP) {
                System.out.println("Сюда уже стреляли.");
            } else {
                return coordinates;
            }
        }
    }

    public static boolean isValid(Board<Unit> board, Coordinates coordinates) {
        return board.isWithIn(coordinates) && !board.isEmpty(coordinates);
    }
}