package dev.chearcode.dialog;

import dev.chearcode.board.Coordinates;

import java.util.List;
import java.util.Scanner;

public class RussianCoordinatesDialog implements Dialog<Coordinates> {
    private static final int FIRST_ROW_ADDRESS = 1;
    private static final List<Character> COLUMN_ADDRESSES = List.of(
            'А',
            'Б',
            'В',
            'Г',
            'Д',
            'Е',
            'Ж',
            'З',
            'И',
            'К'
    );


    private final String title;
    private final String errorMessage;
    private final Scanner scanner;

    public RussianCoordinatesDialog(String title, String errorMessage) {
        this.title = title;
        this.errorMessage = errorMessage;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Coordinates input() {
        System.out.println(title);

        while (true) {
            try {
                String data = scanner.nextLine();
                if (isValid(data)) {
                    return parseCoordinates(data);
                }
            } catch (IllegalArgumentException ignored) {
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
        return Integer.parseInt(rowAddress) - 1;
    }

    private int toColumn(char columnAddress) {
        for (int index = 0; index < COLUMN_ADDRESSES.size(); index++) {
            char col = COLUMN_ADDRESSES.get(index);
            if (col == columnAddress) {
                return index;
            }
        }
        throw new IllegalArgumentException("Incorrect columnAddress: " + columnAddress);
    }

    private boolean isValid(String data) {
        if (data == null || data.isBlank()) {
            return false;
        }
        char first = data.charAt(0);
        if (!COLUMN_ADDRESSES.contains(first)) {
            return false;
        }
        try {
            int number = Integer.parseInt(data.substring(1));
            return number >= FIRST_ROW_ADDRESS && number <= COLUMN_ADDRESSES.size();
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            return false;
        }
    }
}
