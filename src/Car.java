public class Car implements Vehicle {

    private final String model;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public void startEngine() {
        System.out.println("Двигатель автомобиля " + model + " запущен");
    }
    @Override
    public String toString() {
        return "Автомобиль: " + model;
    }
}
