public class Monster extends Character {
    public Monster(String name , int maxHealth ) {
        super(name, maxHealth);
    }
    @Override
    public String toString() {
        if (getCurrentHealth() <= 0 ) {
            return String.format("%s is a monster and is dead", getName());
        }
        return String.format("%s is a monster with %d HP", getName(), getCurrentHealth());
    }
    @Override
    public void attack(Character player) {
        player.takeDamage(7);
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