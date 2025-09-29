
import java.util.ArrayList;
import java.util.List;

public abstract  class Character {
    private final int maxHealth;  
    private int currentHealth;  
    private final String name;
    private final Weapon weapon;
    private static List<Character> allCharacters = new ArrayList<>(); 
    public Character(String name, int maxHealth, Weapon weapon) {
        this.maxHealth = maxHealth;
        this.weapon = weapon;
        this.currentHealth = maxHealth;
        this.name = name;
        allCharacters.add(this);
        // this.allCharacters =  allCharacters.add(new Character(name, maxHealth));
    }

    public int getMaxHealth() {
        return maxHealth;
    }
    public int getCurrentHealth() {
        return currentHealth;
    }
    public String getName() {
        return name;
    }
    public Weapon getWeapon() {
        return weapon;
    }
    protected void setCurrentHealth(int ch) {
        this.currentHealth = ch;
    }
    @Override
    public String toString() {
        if (this.currentHealth <= 0 ) {
            return String.format("%s : KO", this.name);
        }
        return String.format("%s : %d/%d", this.name, this.currentHealth, this.maxHealth);
    }

    abstract public void takeDamage(int damage) throws DeadCharacterException;;
    abstract public void attack(Character player) throws DeadCharacterException;;

    /************************* */
    public static String printStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("------------------------------------------\n");
        if (allCharacters.isEmpty()) {
            sb.append("Nobody's fighting right now !\n");
        } else {
            sb.append("Characters currently fighting :\n");
            for (Character c : allCharacters) {
                sb.append(" - " + c.toString()).append("\n");
            }
        }
        sb.append("------------------------------------------\n");
        return sb.toString();
    }

    public static Character fight(Character c1, Character c2) {
        while (c1.getCurrentHealth() > 0 && c2.getCurrentHealth() > 0) {
            try {
                
                c1.attack(c2);
            } catch (DeadCharacterException e) {
                break;
            }
            
            if (c2.getCurrentHealth() <= 0) {
                return c1;
            }
            try { 
                c2.attack(c1);
            } catch (DeadCharacterException e) {
                break;
            }
            if (c1.getCurrentHealth() <= 0) {
                return c2;
            }
        }
        return null;  // fallback, ideally never reached
    }
    /************************* */
    // public static void main(String[] args) {
    //     System.out.print(Character.printStatus());

    //     Character aragorn = new Character("Aragorn", 20);
    //     Character uruk = new Character("Uruk", 15);

    //     System.out.print(Character.printStatus());

    //     Character winner = Character.fight(aragorn, uruk);

    //     System.out.println("winner " + winner.toString());
    //     System.out.print(Character.printStatus());
    // }
}