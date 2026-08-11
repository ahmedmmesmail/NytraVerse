package game;

import characters.Enemy;
import characters.Hero;

import java.util.Scanner;

public class Battle {
    public static void battleScreen(Enemy enemy, Hero hero, Scanner scanner) {
        while (enemy.getHealth() > 0 && hero.getHealth() > 0) {

            System.out.println("\n" +
                    "================================\n" +
                    "           BATTLE\n" +
                    "================================\n" +
                    "\n" +
                    enemy.getName() + " (enemy) HP: " + enemy.getHealth() + "\n" +
                    "your HP: " + hero.getHealth() + "\n" +
                    "\n" +
                    "================================\n" +
                    "1. Attack\n" +
                    "2. Run\n" +
                    "0. Exit"
            );

            int battleCommand = scanner.nextInt();

            while (!(battleCommand >= 0 && battleCommand <= 2)) {
                System.out.println("invalid command! \n try again:");
                battleCommand = scanner.nextInt();
            }

            if (battleCommand == 0) {
                System.out.println("Thanks to play");
                return;
            } else if (battleCommand == 1) {
                if (enemy.getHealth() > 0) hero.attack(enemy);
                if (hero.getHealth() > 0) enemy.attack(hero);
            } else {
                System.out.println(hero.getName() + " is running");
            }
            if (enemy.getHealth() <= 0) System.out.println("you won :)");
            if (hero.getHealth() <= 0) System.out.println("game over :(");
        }
    }
}
