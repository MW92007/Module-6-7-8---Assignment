package game;

public class RangedAttackStrategy implements AttackStrategy {

    @Override
    public int calculateDamage(int baseStrength, int bonus) {
        return baseStrength + bonus;
    }
}