
import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;
    
    public Planet() {
        // this.x = 0.0;
        // this.y = 0.0;
        // this.z = 0.0;
        // this.name = "Soleil";
        super();
        this.centerStar = new Star();
    }
    public Planet(String name ,double x, double y, double z,Star centerStar) {
        // this.x = x;
        // this.y = y;
        // this.z = z;
        // this.name = name;
        super(name, x, y, z);
        this.centerStar = centerStar;
    }
    public Star getCenterStar() {
        return centerStar;
    }
    public void setcenterStar(Star centerStar) {
        this.centerStar = centerStar;
    }
    @Override
    public String toString() {
        double distance = CelestialObject.getDistanceBetween(this, centerStar);
        // return getName() + " circles around " + centerStar.getName() + " at the " + distance + " AU";
        return String.format("%s circles around %s at the %.3f AU",getName(), centerStar.getName() ,distance);
    }
    @Override
    public boolean equals(Object c) {
        if (c == null || getClass() != c.getClass()) {
            return false; 
        } else if (this == c) {
            return true;
        }
        Planet c1 = (Planet) c ;
        return 
         Double.compare(x, c1.x) == 0 
        && Double.compare(y, c1.y) == 0 
        && Double.compare(z, c1.z) == 0 
        // && Double.compare(centerStar, c1.centerStar) == 0 
        && Objects.equals(name, c1.name);
    }
    @Override
    public int hashCode() {
        return centerStar != null ? centerStar.hashCode() : 0;
    }
    //main
    public static void main(String[] args) {
        Planet earth = new Planet();
        Planet naboo = new Planet("Naboo", 17.4389, 8349.1, 8943.92, new Star("Betelgeuse", 128.23, -12.82, 32.328, 1289.3));

        System.out.println(naboo.toString());
        System.out.println(earth.toString());
        System.out.println(naboo.getCenterStar().toString());
    }
}