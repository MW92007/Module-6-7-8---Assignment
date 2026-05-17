package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.Player;
import game.Item;

public class StrengthTest {

    @Test
    void testStrengthCalculation() {

        Player player = new Player("Hero", 20, 10);

        int total = player.getStrength() + player.getTotalWeaponBonus();

        assertEquals(10, total);
    }
}