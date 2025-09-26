
import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;
    public double getMagnitude() {
        return magnitude;
    }
    public Star() {
        // this.x = 0.0;
        // this.y = 0.0;
        // this.z = 0.0;
        // this.mass = 0;
        super();
        this.magnitude = 0.0;
        // this.name = "Soleil";
    }
    public Star(String name ,double x, double y, double z,double magnitude, int mass) {
        // this.x = x;
        // this.y = y;
        // this.z = z;
        // this.mass = mass;
        // this.name = name;
        super(name,x,y,z,mass);
        this.magnitude = magnitude;
    }
    public void setMagnitude(double magnitude) {
        this.magnitude = magnitude;
    }
    @Override
    public String toString() {
        return String.format("%s shines at the %.3f magnitude",name, magnitude);
    }
    @Override
    public boolean equals(Object c) {
        if (c == null || getClass() != c.getClass()) {
            return false; 
        } else if (this == c) {
            return true;
        }
        Star c1 = (Star) c ;
        return 
         Double.compare(x, c1.x) == 0 
        && Double.compare(y, c1.y) == 0 
        && Double.compare(z, c1.z) == 0 
        && Double.compare(magnitude, c1.magnitude) == 0 
        && Objects.equals(name, c1.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name,x,y,z,magnitude);
    }
    //main
    // public static void main(String[] args) {
    //     Star star = new Star();
    //     Star star2 = new Star();
    //     Star proxima = new Star("Proxima", 18.389, 832.32, 218, 0.4);
        
    //     System.out.println(star.toString());
    //     System.out.println(proxima.toString());
    //     System.out.println(star.equals(star2));
    //     System.out.println(star.equals(proxima));
    // }
}