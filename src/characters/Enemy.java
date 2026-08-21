package characters;

public class Enemy extends Character {


    public Enemy(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }


    @Override
    public void attack(Character enemy) {
        int damage = this.getAttack() - enemy.getDefense();
        if (damage < 0) damage = 0;
        enemy.setHealth(enemy.getHealth() - (damage));
        System.out.println("\n" + this.getName() +
                " damaged " + enemy.getName() +
                " (enemy) by " + damage + "."
        );
    }
}
