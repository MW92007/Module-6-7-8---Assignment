package game;

public class CombatSystem {

    public static String attack(Entities attacker, Entities target, int bonus) {

        int damage;

        if (attacker instanceof Player player) {
            damage = player.calculateAttackDamage(bonus);
        } else {
            damage = attacker.getStrength() + bonus;
        }

        target.takeDamage(damage);

        String result = attacker.getName() + " attacks " + target.getName()
                + " for " + damage + " damage.";

        if (target.isDead()) {
            result += " " + target.getName() + " has been defeated.";
        }

        return result;
    }
}