public class main {

     public static void main(String[] args) {
        Weapon narsil = new Weapon("Narsil", 15);
        Weapon baguette = new Weapon("Baguette magique", 20);
        Weapon massue = new Weapon("Massue", 8);
        Monster troll = new Monster("Troll", 30,  massue);
        Sorcerer dumbledore = new Sorcerer("Dumbledore", 25, 5, baguette);
        Templar alistair = new Templar("Alistair", 18, 2, 3, narsil);
        
        Sorcerer x = new Sorcerer("xx", 20, 2 , null);
        Sorcerer Y = new Sorcerer("yy", 30, 4 , new Weapon("nem", 16));
        x.attack(Y);
        Character.fight(alistair, troll);

        System.out.println(Character.printStatus());
    }
}