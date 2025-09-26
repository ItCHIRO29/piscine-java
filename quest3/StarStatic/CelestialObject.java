

public class CelestialObject {
    public double x,y,z;
    public String name;
    public static final double KM_IN_ONE_AU = 150000000.0;
    public CelestialObject() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.name = "Soleil";
    }
    public CelestialObject(String name ,double x, double y, double z ) {
        this.x = x;
        this.y = y;
        this.z = z;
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
    // public static void main(String[] args) {
    //     CelestialObject defaultStar = new CelestialObject();
    //     CelestialObject earth = new CelestialObject("Terre", 1.0, 2.0, 2.0);

    //     System.out.println(CelestialObject.getDistanceBetween(defaultStar, earth));
    //     System.out.println(CelestialObject.getDistanceBetweenInKm(defaultStar, earth));
    //     System.out.println(CelestialObject.KM_IN_ONE_AU);
    // }
}