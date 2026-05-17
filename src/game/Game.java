package game;

import java.util.Scanner;
import java.util.ArrayList;

public class Game {

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }

    public void start() {

        Scanner scanner = new Scanner(System.in);
        GameManager gm = GameManager.getInstance();

        // PLAYER SETUP
        gm.setPlayer(new Player("Lexi", 20, 5));
        Player player = gm.getPlayer();

        System.out.println("Choose a weapon: sword / bow / axe");
        String weaponChoice = scanner.nextLine();

        try {
            Weapon weapon = WeaponFactory.createWeapon(weaponChoice);
            player.addWeapon(weapon);

            System.out.println("You equipped: " + weapon.getName());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid weapon. You start unarmed.");
        }


        // WORLD SETUP
        setupWorld();

        System.out.println("Welcome to the dungeon.");

        System.out.println(gm.getCurrentRoom().getName());
        System.out.println(gm.getCurrentRoom().getDescription());


        // GAME LOOP
        while (!player.isDead()) {

            Room currentRoom = gm.getCurrentRoom();

            System.out.println("\n----------------");
            System.out.println(currentRoom.getName());
            System.out.println(currentRoom.getDescription());
            System.out.println(currentRoom.getExitList());

            System.out.println("\n1. Move");
            System.out.println("2. Inspect game.Room");
            System.out.println("3. Fight game.Enemy");
            System.out.println("4. Show Map");
            System.out.println("5. game.Player Stats");
            System.out.println("6. Inventory");
            System.out.println("7. Pick Up game.Item");
            System.out.println("8. Quit");
            System.out.print("> ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Direction: ");
                    String direction = scanner.nextLine();
                    move(direction);
                }

                case 2 -> inspectRoom();

                case 3 -> fightEnemy();

                case 4 -> printMap();

                case 5 -> System.out.println(player.inspect());

                case 6 -> showInventory();

                case 7 -> pickUpItem();

                case 8 -> {
                    System.out.println("Goodbye.");
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }

            if (player.isDead()) {
                System.out.println("You died.");
            }
        }
    }

    // WORLD SETUP
    private void setupWorld() {

        GameManager gm = GameManager.getInstance();

        Room start = new Room("Start game.Room", "A cold stone chamber.");
        Room hub = new Room("Hub", "Three paths lie ahead.");
        Room end = new Room("Treasure game.Room", "You found the final chamber.");

        Room a1 = new Room("Forest Entrance", "Tall trees block the light.");
        Room a2 = new Room("Forest Path", "The forest feels alive.");
        Room a3 = new Room("Forest Shrine", "A sacred overgrown shrine.");

        Room b1 = new Room("Cave Mouth", "A damp cave entrance.");
        Room b2 = new Room("Deep Cave", "Water echoes in the darkness.");
        Room b3 = new Room("Crystal Cave", "Glowing crystals illuminate the cave.");

        Room c1 = new Room("Ruined Hall", "Ancient stone corridors.");
        Room c2 = new Room("Library", "Dusty shelves of forgotten knowledge.");
        Room c3 = new Room("Throne game.Room", "A broken throne stands silently.");

        start.setEast(hub);
        hub.setWest(start);

        hub.setNorth(a1);
        a1.setSouth(hub);

        a1.setEast(a2);
        a2.setWest(a1);

        a2.setEast(a3);
        a3.setWest(a2);

        hub.setEast(b1);
        b1.setWest(hub);

        b1.setEast(b2);
        b2.setWest(b1);

        b2.setEast(b3);
        b3.setWest(b2);

        hub.setSouth(c1);
        c1.setNorth(hub);

        c1.setEast(c2);
        c2.setWest(c1);

        c2.setEast(c3);
        c3.setWest(c2);

        a3.setNorth(end);
        b3.setNorth(end);
        c3.setNorth(end);

        // ENEMIES + ITEMS
        a1.addEntity(new Enemy("Wolf", 8, 3,
                new Item("Fang", "Sharp wolf tooth", 2)));

        a2.addEntity(new Enemy("Alpha Wolf", 14, 5,
                new Item("Alpha Fang", "Powerful beast tooth", 4)));

        b1.addEntity(new Enemy("Bat", 6, 2,
                new Item("Wing", "Fragile bat wing", 1)));

        b2.addEntity(new Enemy("Cave Slime", 12, 4,
                new Item("Acid Goo", "Corrosive material", 2)));

        b3.addEntity(new Enemy("Crystal Golem", 18, 6,
                new Item("Crystal Core", "Highly valuable core", 5)));

        c1.addEntity(new Enemy("Skeleton", 10, 4,
                new Item("Bone", "Old skeletal fragment", 1)));

        c2.addEntity(new Enemy("Cursed Mage", 16, 6,
                new Item("Spell Tome", "Dark magic book", 4)));

        c3.addEntity(new Enemy("Ancient Guardian", 22, 8,
                new Item("Broken Core", "Ancient energy source", 6)));

        end.addItem(new Item("Treasure Chest", "Contains ultimate reward.", 10));

        gm.setCurrentRoom(start);
    }

    // MOVEMENT
    private void move(String direction) {

        GameManager gm = GameManager.getInstance();
        Room currentRoom = gm.getCurrentRoom();

        Room nextRoom = switch (direction.toLowerCase()) {
            case "north" -> currentRoom.getNorth();
            case "south" -> currentRoom.getSouth();
            case "east" -> currentRoom.getEast();
            case "west" -> currentRoom.getWest();
            default -> null;
        };

        if (nextRoom == null) {
            System.out.println("You can't go that way.");
        } else {
            gm.setCurrentRoom(nextRoom);
            System.out.println("You entered: " + nextRoom.getName());
            System.out.println(nextRoom.getDescription());
        }
    }

    // COMBAT
    private void fightEnemy() {

        GameManager gm = GameManager.getInstance();
        Room currentRoom = gm.getCurrentRoom();
        Player player = gm.getPlayer();

        if (currentRoom.getEntities().isEmpty()) {
            System.out.println("There are no enemies here.");
            return;
        }

        Entities entity = currentRoom.getEntities().get(0);

        if (entity instanceof Enemy enemy) {

            int bonus = player.getTotalWeaponBonus();

            System.out.println(
                    CombatSystem.attack(player, enemy, bonus)
            );

            if (!enemy.isDead()) {
                System.out.println(
                        CombatSystem.attack(enemy, player, 0)
                );
            }

            if (enemy.isDead()) {
                System.out.println("game.Enemy defeated.");
                currentRoom.removeEntity(enemy);
            }
        }
    }


    // ROOM INSPECT
    private void inspectRoom() {

        GameManager gm = GameManager.getInstance();
        Room currentRoom = gm.getCurrentRoom();

        System.out.println("\n== " + currentRoom.getName() + " ==");
        System.out.println(currentRoom.getDescription());

        System.out.println("\nExits:");
        System.out.println(currentRoom.getExitList());

        System.out.println("\ngame.Entities:");
        if (currentRoom.getEntities().isEmpty()) {
            System.out.println("None");
        } else {
            for (Entities entity : currentRoom.getEntities()) {
                System.out.println("- " + entity.getName());
            }
        }

        System.out.println("\nItems:");
        if (currentRoom.getItems().isEmpty()) {
            System.out.println("None");
        } else {
            for (Item item : currentRoom.getItems()) {
                System.out.println("- " + item.getName());
            }
        }
    }


    // MAP
    private void printMap() {

        GameManager gm = GameManager.getInstance();

        System.out.println("\n===== WORLD MAP =====");

        System.out.println("""
                          [A1] - - [A2] - - [A3] - -
                            -                      -
                [START] - [HUB] - [B1][B2][B3] - [END]
                            -                      -
                          [C1] - - [C2] - - [C3] - -
                """);

        System.out.println("You are currently in: " +
                gm.getCurrentRoom().getName());

        System.out.println("=====================\n");
    }


    // INVENTORY
    private void pickUpItem() {

        GameManager gm = GameManager.getInstance();
        Player player = gm.getPlayer();
        Room currentRoom = gm.getCurrentRoom();

        if (currentRoom.getItems().isEmpty()) {
            System.out.println("There are no items here.");
            return;
        }

        for (Item item : new ArrayList<>(currentRoom.getItems())) {
            player.addItem(item);
            currentRoom.removeItem(item);
            System.out.println("Picked up: " + item.getName());
        }
    }

    private void showInventory() {

        GameManager gm = GameManager.getInstance();
        Player player = gm.getPlayer();

        System.out.println("\n=== INVENTORY ===");

        if (player.getInventory().isEmpty()) {
            System.out.println("Empty");
            return;
        }

        for (Item item : player.getInventory()) {
            System.out.println("- " + item.getName());
        }
    }
}
