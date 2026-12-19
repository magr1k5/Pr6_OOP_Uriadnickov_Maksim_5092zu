public class Truck implements Vehicle {

    private final String model;

    public Truck(String model) {
        this.model = model;
    }

    @Override
    public void startEngine() {
        System.out.println("Двигатель грузовика " + model + " запущен");
    }

    @Override
    public String toString() {
        return "Грузовик: " + model;
    }
}