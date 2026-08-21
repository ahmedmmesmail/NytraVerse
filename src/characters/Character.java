package characters;

public abstract class Character {
    private String name;
    private int health;
    private int attack;
    private int defense;

    public Character(
            String name,
            int health,
            int attack,
            int defense
    ) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public abstract void attack(Character character);
}
