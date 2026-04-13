public class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int speed, int fuel_level) {
        super(brand, speed, fuel_level);
    }

    @Override
    public void accelerate() {
        speed = speed + 10;
        fuel_level = fuel_level - 15;
        System.out.println("Motorcycle accelerates via the throttle");
        System.out.println("Current speed: " + speed + " km/h");
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle has stopped. Current speed: " + speed + " km/h");
    }

    @Override
    public void gas() {
        fuel_level = fuel_level + 20;
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }
}