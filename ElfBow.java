import java.util.List;

public class ElfBow implements Weapon {
    public String getName() { return "Arco Élfico"; }
    public int getBaseDamage() { return 12; }
    public int getManaCost() { return 15; }
    public boolean canEquip(Character c) { return c.dexterity >= 8; }
    public void useEffect(Character target, BattleContext context) {
        for (Character enemy : context.getEnemiesOf(target)) {
            enemy.takeDamage(5);
            System.out.println(enemy.name + " foi atingido pela chuva de flechas.");
        }
    }
}