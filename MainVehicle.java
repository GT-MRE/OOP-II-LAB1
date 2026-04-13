public class MainVehicle {
    public static void main(String[] args) {
        Sedan sedan = new Sedan("Mazda", 0, 70);

        Vehicle v = sedan;
        v.accelerate();

        sedan.accelerate(40);
    
    }
}