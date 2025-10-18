import java.util.*;

public class StrategyRPGV2 {
    public static void main(String[] args) {
        Character warrior = new Warrior("Bjorn");
        Character mage = new Mage("Eldrin");
        Character archer = new Archer("Lyra");

        warrior.equipWeapon(new LongSword());
        mage.equipWeapon(new ArcaneStaff());
        archer.equipWeapon(new ElfBow());

        List<Character> teamA = Arrays.asList(warrior);
        List<Character> teamB = Arrays.asList(mage, archer);

        int round = 1;
        while (warrior.isAlive() && (mage.isAlive() || archer.isAlive())) {
            System.out.println("\n===== RODADA " + round + " =====");

            warrior.processEffects();
            if (warrior.isAlive()) warrior.attack(mage, new BattleContext(warrior, teamA, teamB));

            for (Character enemy : teamB) {
                if (enemy.isAlive()) {
                    enemy.processEffects();
                    enemy.attack(warrior, new BattleContext(enemy, teamB, teamA));
                }
            }

            round++;
        }

        System.out.println("\n===== FIM DE BATALHA =====");
        if (warrior.isAlive()) {
            System.out.println("Vitória de " + warrior.name);
        } else {
            System.out.println("Guerreiro caiu. Vitória dos magos e arqueiros!");
        }
    }
}