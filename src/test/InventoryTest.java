package test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import game.Player;

public class InventoryTest {

    @Test
    void testEmptyInventory() {

        Player player = new Player("Hero", 20, 10);

        Assertions.assertTrue(player.getInventory().isEmpty());
    }
}