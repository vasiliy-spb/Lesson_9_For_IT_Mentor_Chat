package dev.chearcode.dialog;

import java.util.Scanner;

public class EnterDialog implements Dialog<String> {
    private final String title;

    public EnterDialog(String title) {
        this.title = title;
    }

    @Override
    public String input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(title);
        scanner.nextLine();
        return "%n";
    }
}