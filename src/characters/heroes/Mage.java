package characters.heroes;

import characters.Hero;
import characters.Character;

public class Mage extends Hero {
    public Mage() {
        super("Dark Wizard", 1, 80, 45, 5);
    }

    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println(
                getName() + " attacked " +
                        enemy.getName() +
                        " with a Arcane Blast for " +
                        damage + " damage."
        );
    }
}
