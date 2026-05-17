package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game.MeleeAttackStrategy;
import game.Player;

public class StrategyTest {

    @Test
    void testMeleeStrategyDamage() {

        Player player = new Player("Hero", 20, 10);
        player.setAttackStrategy(new MeleeAttackStrategy());

        int damage = player.calculateAttackDamage(0);

        assertEquals(12, damage); // 10 + melee bonus
    }
}