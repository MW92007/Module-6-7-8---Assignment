package game;

public class MeleeAttackStrategy implements AttackStrategy {

    @Override
    public int calculateDamage(int baseStrength, int bonus) {
        return baseStrength + bonus + 2;
    }
}