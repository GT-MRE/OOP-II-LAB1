public class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String brand, int speed, int fuel_level) {
        super(brand, speed, fuel_level);
    }

    @Override
    public void accelerate() {
        speed = speed + 20;
        fuel_level = fuel_level - 25;
        System.out.println("Sports car accelerates via accelerator pedal");
        System.out.println("Current speed: " + speed + " km/h");
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sports car has stopped. Current speed: " + speed + " km/h");
    }

    @Override
    public void gas() {
        fuel_level = fuel_level + 25;
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void start() {
        System.out.println("Sports car is starting...");
    }

    @Override
    public void honk() {
        System.out.println("Sports car is honking...");
    }
}