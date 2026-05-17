package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.WeaponFactory;
import game.Weapon;

public class WeaponFactoryTest {

    @Test
    void testCreateSword() {

        Weapon weapon = WeaponFactory.createWeapon("sword");

        assertNotNull(weapon);

        assertEquals("sword", weapon.getName().toLowerCase().replace("game.", ""));
    }

    @Test
    void testInvalidWeaponThrowsException() {

        assertThrows(IllegalArgumentException.class, () -> {
            WeaponFactory.createWeapon("invalid");
        });
    }
}