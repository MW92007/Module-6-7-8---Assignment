package game;

public class WeaponFactory {

    public static Weapon createWeapon(String type) {

        return switch (type.toLowerCase()) {

            case "sword" -> new Sword();
            case "bow" -> new Bow();
            case "axe" -> new Axe();

            default -> throw new IllegalArgumentException(
                    "Unknown weapon: " + type
            );
        };
    }
}