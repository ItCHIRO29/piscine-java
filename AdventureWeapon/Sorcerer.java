public class Sorcerer extends Character implements Healer {
    private final int healCapacity;
    private final Weapon w;

    public Sorcerer(String name , int maxHealth, int healCapacity ,Weapon w) {
        super(name, maxHealth, w);
        this.w =w ;
        this.healCapacity = healCapacity;
    }
    @Override
    public int getHealCapacity() {
        return healCapacity;
    }
    @Override
    public void heal(Character player) {
        player.setCurrentHealth(player.getCurrentHealth() + healCapacity);
        if (player.getCurrentHealth() >  player.getMaxHealth()) {
            player.setCurrentHealth(player.getMaxHealth());
        }
    }
    @Override
    public String toString() {
        if (this.getCurrentHealth() <= 0 ) {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP. He has the weapon %s", getName(), getHealCapacity(), w.toString());
        }
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP. He has the weapon %s", getName(), getCurrentHealth(), getHealCapacity(),w.toString());
    }
    @Override
    public void attack(Character player) {
        heal(this);
        if (player.weapon != null) {
            player.takeDamage(weapon.getDamage());
        } else {
            player.takeDamage(10);
        }
    }
    @Override
    public void takeDamage(int damage){
        // currentHealth -= damage;
        // int damageReduced =  damage - Math.round((damage * 80 ) / 100);
        setCurrentHealth(getCurrentHealth() - damage);
        if (getCurrentHealth() <= 0) {
            setCurrentHealth(0);
        }
    }
    // public static void main(String[] args) {
    //     Sorcerer gandalf = new Sorcerer("Gandalf", 20, 5);
    //     Character frodon = new Character("Frodon", 20);
    //     Sorcerer saroumane = new Sorcerer("saroumane", 10, 3);
    //     /////
    //     Sorcerer ron = new Sorcerer("Ron Weasley", 20, 1);
    //     Sorcerer dor = new Sorcerer("Dumbledore", 30, 8);

    //     ron.takeDamage(12);
    //     dor.heal(ron);
    //     dor.heal(ron);

    //     Character.fight(frodon, saroumane);
        
    //     gandalf.heal(frodon);

    //     System.out.println(Character.printStatus());
    // }

}