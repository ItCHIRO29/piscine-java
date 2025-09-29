
public class DeadCharacterException extends RuntimeException {
    private final Character player;
    
    public DeadCharacterException(Character player) {
        this.player = player;
    }

    @Override
    public String getMessage() {
        String type = "" ;
        if (this.player instanceof Sorcerer) {
            type = "sorcerer";
        } else if (this.player instanceof Templar) {
            type = "templar";
        } else if (this.player instanceof Monster) {
            type = "monster";
        }
        return String.format("The %s %s is dead.", type, this.player.getName());
    }
}