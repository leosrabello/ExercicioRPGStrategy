import java.util.*;

public abstract class Character {
    protected String name;
    protected int strength, dexterity, intelligence;
    protected int health, mana;
    protected Weapon equippedWeapon;
    protected List<StatusEffect> effects = new ArrayList<>();

    public Character(String name, int str, int dex, int intl, int health, int mana) {
        this.name = name;
        this.strength = str;
        this.dexterity = dex;
        this.intelligence = intl;
        this.health = health;
        this.mana = mana;
    }

    public void equipWeapon(Weapon weapon) {
        if (weapon.canEquip(this)) {
            equippedWeapon = weapon;
            System.out.println(name + " equipou " + weapon.getName());
        } else {
            System.out.println(name + " não possui atributos para usar " + weapon.getName());
        }
    }

    public void attack(Character target, BattleContext context) {
        if (equippedWeapon == null) {
            System.out.println(name + " tentou atacar, mas não possui arma!");
            return;
        }
        if (mana < equippedWeapon.getManaCost()) {
            System.out.println(name + " não tem mana suficiente para usar " + equippedWeapon.getName());
            return;
        }

        mana -= equippedWeapon.getManaCost();
        int damage = equippedWeapon.getBaseDamage();

        if (Math.random() < 0.2) {
            damage *= 2;
            System.out.println("💥 CRÍTICO!");
        }

        target.takeDamage(damage);
        System.out.println(name + " atacou " + target.name + " com " + equippedWeapon.getName() + " causando " + damage + " de dano.");
        equippedWeapon.useEffect(target, context);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (health < 0) health = 0;
    }

    public void applyEffect(StatusEffect effect) {
        effects.add(effect);
        System.out.println(name + " recebeu o efeito: " + effect.getName());
    }

    public void processEffects() {
        Iterator<StatusEffect> it = effects.iterator();
        while (it.hasNext()) {
            StatusEffect e = it.next();
            e.apply(this);
            if (e.isFinished()) {
                System.out.println(name + " não está mais sob efeito de " + e.getName());
                it.remove();
            }
        }
    }

    public boolean isAlive() { return health > 0; }

    public abstract String getClassName();
}