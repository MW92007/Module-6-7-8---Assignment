package game;

public class Bow implements Weapon {

    private final String name = "game.Bow";
    private final int strengthModifier;

    public Bow() {
        this.strengthModifier = 3;
    }

    @Override
    public int getStrengthModifier() {
        return strengthModifier;
    }

    @Override
    public String getName() {
        return name;
    }
}