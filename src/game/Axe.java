package game;

public class Axe implements Weapon {

    private final String name = "game.Axe";
    private final int strengthModifier;

    public Axe() {
        this.strengthModifier = 8;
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