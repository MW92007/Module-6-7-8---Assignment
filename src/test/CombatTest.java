package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.Player;
import game.Enemy;
import game.CombatSystem;

public class CombatTest {

    @Test
    void testDamageReducesHealth() {

        Player player = new Player("Hero", 20, 10);
        Enemy enemy = new Enemy("Slime", 10, 2, null);

        int before = enemy.getHp();

        CombatSystem.attack(player, enemy, 10);

        assertTrue(enemy.getHp() < before);
    }
}