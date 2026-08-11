package game;

import characters.Enemy;
import characters.Hero;

import java.util.Random;
import java.util.Scanner;

public class Game {
    Hero warrior = new Hero("Brave Knight", 1, 150, 25, 20);
    Hero mage = new Hero("Dark Wizard", 1, 80, 45, 5);
    Hero ninja = new Hero("Shadow Ninja", 1, 100, 35, 10);
    Hero giant = new Hero("Iron Giant", 1, 200, 15, 30);

    Enemy goblin = new Enemy("Goblin Scout", 60, 15, 5);
    Enemy skeleton = new Enemy("Skeleton Archer", 75, 25, 8);
    Enemy orc = new Enemy("Orc Warrior", 130, 30, 15);
    Enemy dragon = new Enemy("Red Dragon", 250, 50, 25);

    public void startGame(Scanner scanner) {


        Random random = new Random();

        Enemy[] enemies = {goblin, skeleton, orc, dragon};

        int randomEnemy = random.nextInt(enemies.length);

        int command = MainMenu.showMainMenu(scanner);

        Hero hero;

        if (command == 0) {
            System.out.println("Thanks to play");
            return;
        }

        while (!(command >= 0 && command < 5)) {
            System.out.println("invalid command! \n try again:");
            command = scanner.nextInt();
        }
        hero = switch (command) {
            case 2 -> mage;
            case 3 -> ninja;
            case 4 -> giant;
            default -> warrior;
        };
        Enemy enemy = enemies[randomEnemy];

        Battle.battleScreen(enemy, hero, scanner);
    }
}
