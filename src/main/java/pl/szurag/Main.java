package pl.szurag;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int choice = new Menu().getChoice();
        int saveOrPrint = new Menu().SaveToFileOrPrint();


        if (saveOrPrint == 2) {
            System.out.println(
                    CodeGenerator.getCode(Type.values()[choice - 1])
            );
        } else {
            SaveToFile.saveToFile(
                    CodeGenerator.getCode(Type.values()[choice - 1])
            );
        }

    }
}