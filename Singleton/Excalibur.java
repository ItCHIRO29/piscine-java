public class Excalibur {
    private final String name;
    private static final Excalibur instance = new Excalibur("Sword");
    private Excalibur(String name) {
        // name = "Sword";
        this.name = name;

    }
    public String getName() {
        return this.name;
    }
    public static Excalibur getInstance() {
        return instance;
    }
    // public static void main(String[] args) {
    //     System.out.println(Excalibur.getInstance().getName());        
    // }
}