package game;

public class Sword implements Weapon {

    private final String name = "game.Sword";
    private final int strengthModifier;

    public Sword() {
        this.strengthModifier = 5;
    }

    @Override
    public int getStrengthModifier() {
        return strengthModifier;
    }

    @Override
    public String getName() {
        return name;
    }
