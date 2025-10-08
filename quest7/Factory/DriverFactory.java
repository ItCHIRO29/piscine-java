public class DriverFactory {
    public static Driver getDriver(String type ) {

        if (type.equalsIgnoreCase("car")) {
            return new CarDriver();
        } else if (type.equalsIgnoreCase("plane")) {
            return new PlaneDriver();
        }  else {
            throw new IllegalArgumentException("Unknown driver type: " + type);
        }
    }
}