package game;

public class Entities {
    private String name;
    private int hp;
    private int strength;

    public Entities(String name, int hp, int strength) {
        this.name = name;
        this.hp = hp;
        this.strength = strength;
    }

    public Entities() {

    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getStrength() {
        return strength;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0;
        }
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public String inspect() {
        return name + " | HP: " + hp + " | Strength: " + strength;
    }
}