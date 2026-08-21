package characters;

public class Hero extends Character{
    private int level;

    public Hero(String name,int level , int health, int attack, int defense) {
        super(name, health, attack, defense);
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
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