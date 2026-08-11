package game;

import java.util.Scanner;

public class MainMenu {
    public static int showMainMenu(Scanner scanner) {
        System.out.print("""
                ================================
                        NytraVerse
                ================================
                
                Welcome, Choose a Hero!
                
                1. warrior
                2. mage
                3. ninja
                4. giant
                0. Exit
                
                Choose:""");

        return scanner.nextInt();
    }
}

