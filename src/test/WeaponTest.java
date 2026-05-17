package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.Player;
import game.Sword;

public class WeaponTest {

    @Test
    void testWeaponBonusCalculation() {

        Player player = new Player("Hero", 20, 10);

        player.addWeapon(new Sword()); // assume +2 or similar

        assertTrue(player.getTotalWeaponBonus() > 0);
    }
}