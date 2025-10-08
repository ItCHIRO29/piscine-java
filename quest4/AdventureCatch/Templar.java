public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;
    private final Weapon w;
    public Templar(String name,int maxHealth, int healCapacity, int shield, Weapon w) {
        super(name, maxHealth, w);
        this.healCapacity = healCapacity;
        this.shield = shield;
        this.w = w;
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
        String weaponInfo = (getWeapon() != null) ? getWeapon().toString() : "no weapon";
        
        if (this.getCurrentHealth() <= 0 ) {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP. He has the weapon %s", getName(),getShield(), getHealCapacity(), weaponInfo);
        }
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d. He has the weapon %s", getName(), getCurrentHealth(), getHealCapacity(), this.shield, weaponInfo);
    }
    @Override
    public void heal(Character player) throws DeadCharacterException{
        if (player.getCurrentHealth() <= 0 || this.getCurrentHealth() <= 0 ) {
            throw new DeadCharacterException(this);
        }
        player.setCurrentHealth(player.getCurrentHealth() + healCapacity);
        if (player.getCurrentHealth() >  player.getMaxHealth()) {
            player.setCurrentHealth(player.getMaxHealth());
        }
    }
    @Override
    public void attack(Character player) throws DeadCharacterException {
        if (player.getCurrentHealth() <= 0 || this.getCurrentHealth() <= 0) {
            throw new DeadCharacterException(this);
        }
        heal(this);
        int damage = (getWeapon() != null) ? getWeapon().getDamage() : 6;
        player.takeDamage(damage);

        // if (player.weapon == null) {
        // } else {
        //     player.takeDamage(weapon.getDamage());
        // }
    }
    @Override
    public void takeDamage(int damage) throws DeadCharacterException{
        if (this.getCurrentHealth() <= 0) {
            throw new DeadCharacterException(this);
        }
        // currentHealth -= damage;
        // int damageReduced =  damage - Math.round((damage * 80 ) / 100);
        setCurrentHealth(getCurrentHealth() - (damage - this.shield));
        if (getCurrentHealth() <= 0) {
            setCurrentHealth(0);
        }
    }
    // public static void main(String[] args) {
    //     Templar alistair = new Templar("Alistair", 20, 5, 4);
    //     Templar roderick = new Templar("Roderick", 10, 3, 2);

    //     Character.fight(alistair, roderick);

    //     alistair.heal(alistair);

    //     System.out.println(Character.printStatus());
    // }
}