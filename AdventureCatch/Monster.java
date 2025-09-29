public class Monster extends Character {
    private final Weapon w; 
    public Monster(String name , int maxHealth , Weapon w) {
        super(name, maxHealth, w);
        this.w = w;
    }
    @Override
    public String toString() {
        String weaponInfo = (getWeapon() != null) ? getWeapon().toString() : "no weapon";
        if (getCurrentHealth() <= 0 ) {
            return String.format("%s is a monster and is dead. He has the weapon %s", getName(), weaponInfo);
        }
        return String.format("%s is a monster with %d HP. He has the weapon %s", getName(), getCurrentHealth(), weaponInfo);
    }
    @Override
    public void attack(Character player) throws DeadCharacterException {
        if (player.getCurrentHealth() <= 0 || this.getCurrentHealth() <= 0) {
            throw new DeadCharacterException(this);
        }
        int damage = (getWeapon() != null) ? getWeapon().getDamage() : 7;
        player.takeDamage(damage);
    }
    @Override
    public void takeDamage(int damage) throws DeadCharacterException{
        if (this.getCurrentHealth() <= 0 || this.getCurrentHealth() <= 0) {
            throw new DeadCharacterException(this);
        }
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