public class TransportFactory {
        public int getTransport(String type) {
            DriverFactory factory = new DriverFactory();
            Driver driver = factory.getDriver(type);
            Transport transport = driver.createTransport();
            return transport.getDistance();
        }
}