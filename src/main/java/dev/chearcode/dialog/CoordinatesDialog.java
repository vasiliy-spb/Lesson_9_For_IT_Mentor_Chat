package dev.chearcode.dialog;

import dev.chearcode.board.Coordinates;

import java.util.List;
import java.util.Scanner;

public class CoordinatesDialog implements Dialog<Coordinates> {
    private static final int FIRST_ROW_ADDRESS = 1;
    private static final char FIRST_COLUMN_ADDRESS = 'A';
    private final String title;
    private final String errorMessage;
    private final Scanner scanner;

    public CoordinatesDialog(String title, String errorMessage) {
        this.title = title;
        this.errorMessage = errorMessage;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Coordinates input() {
        System.out.println(title);

        while (true) {
            String data = scanner.nextLine().toUpperCase();
            if (isValid(data)) {
                return parseCoordinates(data);
            }
            System.out.println(errorMessage);
        }
    }

    private Coordinates parseCoordinates(String data) {
        char columnAddress = data.charAt(0);
        int column = toColumn(columnAddress);
        int row = toRow(data);
        return new Coordinates(row, column);
    }

    private int toRow(String data) {
        String rowAddress = data.substring(1);
        return Integer.parseInt(rowAddress) - FIRST_ROW_ADDRESS;
    }

    private int toColumn(char columnAddress) {
        return columnAddress - FIRST_COLUMN_ADDRESS;
    }

    private boolean isValid(String data) {
        if (data == null || data.isBlank() || data.length() < 2) {
            return false;
        }
        try {
            String rowAddress = data.substring(1);
            Integer.parseInt(rowAddress);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
