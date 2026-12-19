public class Motorcycle implements Vehicle{
    private final String model;

    public Motorcycle(String model) {
        this.model = model;
    }

    @Override
    public void startEngine() {
        System.out.println("Двигатель мотоцикла " + model + " запущен");
    }

    @Override
    public String toString() {
        return "Мотоцикл: " + model;
    }
}
