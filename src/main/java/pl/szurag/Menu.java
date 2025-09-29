package pl.szurag;

import java.util.Scanner;

public class Menu {
    public int getChoice() throws InterruptedException {
        System.out.println("Select code type:");

        int i = 1;
        for (Type type : Type.values()) {
            System.out.println(i + ". " + type);
            i++;
        }

        Scanner scanner = new Scanner(System.in);

        int choice = scanner.nextInt();

        if (choice < 1 || choice > Type.values().length) {
            System.out.println("Invalid choice");
            getChoice();
        }

        return choice;
    }

    public int SaveToFileOrPrint() {
        System.out.println("Do you want to save the code to a file or print it to the console?");
        System.out.println("1. Save to file");
        System.out.println("2. Print to console");

        Scanner scanner = new Scanner(System.in);

        int choice = scanner.nextInt();

        if (choice < 1 || choice > 2) {
            System.out.println("Invalid choice");
            SaveToFileOrPrint();
        }

        return choice;
    }
}
