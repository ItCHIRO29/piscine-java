public class Star extends CelestialObject {
    public double magnitude;
    public double getMagnitude() {
        return magnitude;
    }
    public static void main(String[] args) {
        Star star = new Star();
        
        System.out.println(star.getName());
        System.out.println(star.getX());
        System.out.println(star.getY());
        System.out.println(star.getZ());
        System.out.println(star.getMagnitude());
    }
}