public abstract class Vehicle {
    protected String brand;
    protected int speed;
    protected int fuel_level;

    public Vehicle(String brand, int speed, int fuel_level) {
        this.brand = brand;
        this.speed = speed;
        this.fuel_level = fuel_level;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    
}