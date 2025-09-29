public class Sorcerer extends Character implements Healer {
    private int healCapacity;

    public Sorcerer(String name , int maxHealth, int healCapacity ) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }
    @Override
    public int getHealCapacity() {
        return healCapacity;
    }
    @Override
    public void heal(Character player) {
        player.setCurrentHealth(player.getCurrentHealth() + healCapacity);
    }
    @Override
    public String toString() {
        if (this.getCurrentHealth() <= 0 ) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", getName(), getHealCapacity());
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", getName(), getCurrentHealth(), getHealCapacity());
    }
    public static void main(String[] args) {
        Sorcerer gandalf = new Sorcerer("Gandalf", 20, 5);
        Character frodon = new Character("Frodon", 20);
        Sorcerer saroumane = new Sorcerer("saroumane", 10, 3);

        Character.fight(frodon, saroumane);
        
        gandalf.heal(frodon);

        System.out.println(Character.printStatus());
    }

}