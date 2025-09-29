public class Monster extends Character {
    private final Weapon w; 
    public Monster(String name , int maxHealth , Weapon w) {
        super(name, maxHealth, w);
        this.w = w;
    }
    @Override
    public String toString() {
        if (getCurrentHealth() <= 0 ) {
            return String.format("%s is a monster and is dead. He has the weapon %s", getName(), w.toString());
        }
        return String.format("%s is a monster with %d HP. He has the weapon %s", getName(), getCurrentHealth(), w.toString());
    }
    @Override
    public void attack(Character player) {
        if (player.weapon != null) {
            player.takeDamage(weapon.getDamage());
        } else {
            player.takeDamage(7);
        }
    }
    @Override
    public void takeDamage(int damage){
        // currentHealth -= damage;
        int damageTaken = (damage * 80 ) / 100;
        setCurrentHealth(getCurrentHealth() - damageTaken);
        if (getCurrentHealth() <= 0) {
            setCurrentHealth(0);
        }
    }
    // public static void main(String[] args) {
    //     Character aragorn = new Character("Aragorn", 20);
    //     Monster slime = new Monster("Slime", 15);

    //     System.out.println(Character.printStatus());

    //     Character winner = Character.fight(aragorn, slime);

    //     System.out.println(Character.printStatus());
    // }
}