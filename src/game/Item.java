package game;

public class Item {
    private String name;
    private String description;
    private int strengthModifier;

    public Item(String name, String description, int strengthModifier) {
        this.name = name;
        this.description = description;
        this.strengthModifier = strengthModifier;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getStrengthModifier() { return strengthModifier; }
}