public class Bus extends Vehicle {
    public Bus(String brand, int speed, int fuel_level) {
        super(brand, speed, fuel_level);
    }

    @Override
    public void accelerate() {
        speed = speed + 5;
        fuel_level = fuel_level - 10;
        System.out.println("Bus accelerates via the accelerator pedal");
        System.out.println("Current speed: " + speed + " km/h");
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus has stopped. Current speed: " + speed + " km/h");
    }

    @Override
    public void gas() {
        fuel_level = fuel_level + 10;
        System.out.println("The fuel level of the bus: " + fuel_level + " liters");
    }
}