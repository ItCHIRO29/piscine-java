
import java.util.Objects;

public class CelestialObject {
    public double x,y,z;
    private int mass;
    public String name;
    public static final double KM_IN_ONE_AU = 150000000.0;
    public CelestialObject() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.mass = 0;
        this.name = "Soleil";
    }
    public CelestialObject(String name ,double x, double y, double z , int mass) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.mass = mass;
        this.name = name;
    }
     public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public String getName() {
        return name;
    }
     public int getMass() {
        return mass;
    }
    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setZ(double z) {
        this.z = z;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setMass(int mass) {
        this.mass = mass;
    }
    public static double getDistanceBetween(CelestialObject c1 , CelestialObject c2) {
        double dx = c1.x - c2.x;
        double dy = c1.y - c2.y;
        double dz = c1.z - c2.z;
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz ); 
        return dist;
    }


    public static double getDistanceBetweenInKm(CelestialObject c1 , CelestialObject c2) {
        double dx = c1.getX() - c2.getX();
        double dy = c1.getY() - c2.getY();
        double dz = c1.getZ() - c2.getZ();
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz ) * KM_IN_ONE_AU; 
        return dist;
    }
    
    @Override
    public String toString() {
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", name, x, y, z);
    }
    @Override
    public boolean equals(Object c) {
        if (this == c) {
            return true;
        }else if (c == null || getClass() != c.getClass()) {
            return false;
        }
        CelestialObject c1 = (CelestialObject) c ;
        return 
        Double.compare(x, c1.x) == 0 
        && Double.compare(y, c1.y) == 0 
        && Double.compare(z, c1.z) == 0 
        && Objects.equals(name, c1.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name,x,y,z);
    }
    public static void main(String[] args) {
        CelestialObject celestialObject = new CelestialObject();
        CelestialObject earth = new CelestialObject("Terre", 1.0, 2.0, 2.0, 0);
        CelestialObject earth1 = new CelestialObject("Terre", 1.0, 2.0, 2.0, 0 );

        System.out.println(earth.toString());
        System.out.println(earth.equals(earth1));
        System.out.println(earth.equals(celestialObject));

        System.out.println(earth.hashCode());
        System.out.println(celestialObject.hashCode());
    }
}