public class Sedan extends Vehicle implements Automobile {
    public Sedan(String brand, int speed, int fuel_level) {
        super(brand, speed, fuel_level);
    }

    @Override
    public void accelerate() {
        speed = speed + 15;
        fuel_level = fuel_level - 20;
        System.out.println("Sedan acceelerates via the accelerator pedal");
        System.out.println("Current speed: " + speed + " km/h");
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    public void accelerate(int extraSpeed) {
        speed = speed + extraSpeed;
        fuel_level = fuel_level - 20;
        System.out.println("Sedan acceelerates via the accelerator pedal");
        System.out.println("Current speed: " + speed + " km/h");
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan has stopped. Current speed: " + speed + " km/h");
    }

    @Override
    public void gas() {
        fuel_level = fuel_level + 30;
        System.out.println("Current fuel level: " + fuel_level + " liters");
    }

    @Override
    public void start() {
        System.out.println("Sedan is starting...");
    }

    @Override
    public void honk() {
        System.out.println("Sedan is honking...");
    }
}