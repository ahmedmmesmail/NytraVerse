package game;

import characters.Enemy;
import characters.Hero;
import characters.enemies.Dragon;
import characters.enemies.Goblin;
import characters.enemies.Orc;
import characters.enemies.Skeleton;
import characters.heroes.*;

import java.util.Random;
import java.util.Scanner;

public class Game {
    Hero warrior = new Warrior();
    Hero mage = new Mage();
    Hero ninja = new Ninja();
    Hero giant = new Giant();

    Enemy goblin = new Goblin();
    Enemy skeleton = new Skeleton();
    Enemy orc = new Orc();
    Enemy dragon = new Dragon();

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
