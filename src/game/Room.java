package game;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private String name;
    private String description;
    private Room north;
    private Room south;
    private Room east;
    private Room west;
    private List<Entities> entities;
    private List<Item> items;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.entities = new ArrayList<>();
        this.items = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getDescription() { return description; }

    public Room getNorth() { return north; }
    public Room getSouth() { return south; }
    public Room getEast() { return east; }
    public Room getWest() { return west; }

    public void setNorth(Room north) { this.north = north; }
    public void setSouth(Room south) { this.south = south; }
    public void setEast(Room east) { this.east = east; }
    public void setWest(Room west) { this.west = west; }

    public List<Entities> getEntities() { return entities; }
    public List<Item> getItems() { return items; }

    public void addEntity(Entities entity) {
        entities.add(entity);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeEntity(Entities entity) {
        entities.remove(entity);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public String getExitList() {
        StringBuilder exits = new StringBuilder("Exits: ");
        if (north != null) exits.append("north ");
        if (south != null) exits.append("south ");
        if (east != null) exits.append("east ");
        if (west != null) exits.append("west ");
        return exits.toString();
    }
}