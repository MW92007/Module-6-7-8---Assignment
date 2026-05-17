package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import game.Player;
import game.Item;

public class PlayerTest {

    @Test
    void testTotalItemBonus() {

        Player player = new Player("Test", 20, 5);

        player.addItem(new Item("Ring", "Boost", 3));
        player.addItem(new Item("Amulet", "Boost", 2));

        Assertions.assertEquals(5, player.getTotalWeaponBonus());
    }

    @Test
    void testEmptyInventory() {

        Player player = new Player("Test", 20, 5);

        Assertions.assertTrue(player.getInventory().isEmpty());
    }

    @Test
    void testWeaponBonusStartsAtZero() {

        Player player = new Player("Test", 20, 5);

        Assertions.assertEquals(0, player.getTotalWeaponBonus());
    }
}