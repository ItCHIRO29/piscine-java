public class Monster extends Character {
    public Monster(String name , int maxHealth ) {
        super(name, maxHealth);
    }
    @Override
    public String toString() {
        if (this.currentHealth <= 0 ) {
            return String.format("%s : is a monster and is dead", this.name);
        }
        return String.format("%s : is a monster with %d HP", this.name, this.currentHealth);
    }
    public static void main(String[] args) {
        Character aragorn = new Character("Aragorn", 20);
        Monster slime = new Monster("Slime", 15);

        System.out.println(Character.printStatus());

        Character winner = Character.fight(aragorn, slime);

        System.out.println(Character.printStatus());
    }
}