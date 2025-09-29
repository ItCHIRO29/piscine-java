public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    public Templar(String name,int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }
    @Override
    public int getHealCapacity() {
        return healCapacity; 
    }
    @Override
    public int getShield() {
        return shield;
    }
    @Override
    public String toString() {
        if (this.getCurrentHealth() <= 0 ) {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", getName(),getShield(), getHealCapacity());
        }
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", getName(), getCurrentHealth(), getHealCapacity(), this.shield);
    }
    @Override
    public void heal(Character player) {
        player.setCurrentHealth(player.getCurrentHealth() + healCapacity);
        if (player.getCurrentHealth() >  player.getMaxHealth()) {
            player.setCurrentHealth(player.getMaxHealth());
        }
    }
    public static void main(String[] args) {
        Templar alistair = new Templar("Alistair", 20, 5, 4);
        Templar roderick = new Templar("Roderick", 10, 3, 2);

        Character.fight(alistair, roderick);

        alistair.heal(alistair);

        System.out.println(Character.printStatus());
    }
}