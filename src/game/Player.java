package game;

import java.util.ArrayList;

public class Player extends Entities{

    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<Weapon> weapons = new ArrayList<>();

    public Player(String name, int health, int strength) {
        super(name, health, strength);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public ArrayList<Item> getInventory() {
        return items;
    }

    public ArrayList<Weapon> getWeapons() {
        return weapons;
    }

    public void addWeapon(Weapon weapon) {

        if (weapon == null) {
            throw new IllegalArgumentException("game.Weapon cannot be null");
        }

        weapons.add(weapon);

        if (weapon.getName().equalsIgnoreCase("bow")) {
            setAttackStrategy(new RangedAttackStrategy());
        } else {
            setAttackStrategy(new MeleeAttackStrategy());
        }
    }

    public int getTotalWeaponBonus() {

        int total = 0;

        for (Weapon weapon : weapons) {
            total += weapon.getStrengthModifier();
        }

        return total;
    }

    @Override
    public String inspect() {

        int itemBonus = 0;
        for (Item item : items) {
            itemBonus += item.getStrengthModifier();
        }

        int weaponBonus = getTotalWeaponBonus();

        int totalStrength = getStrength() + itemBonus + weaponBonus;

        return "Name: " + getName() +
                "\nHP: " + getHp() +
                "\nBase Strength: " + getStrength() +
                "\ngame.Weapon Bonus: " + weaponBonus +
                "\ngame.Item Bonus: " + itemBonus +
                "\nTotal Strength: " + totalStrength;
    }

    private AttackStrategy attackStrategy;

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    public int calculateAttackDamage(int bonus) {

        if (attackStrategy == null) {
            return getStrength() + bonus;
        }

        return attackStrategy.calculateDamage(getStrength(), bonus);
    }
}