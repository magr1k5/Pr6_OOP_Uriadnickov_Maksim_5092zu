import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        VehicleRegistry registry = VehicleRegistry.get();
        System.out.println("Один экземпляр реестра: " + (registry == VehicleRegistry.get()));

        while (true) {


            System.out.println("1. Создать автомобиль");
            System.out.println("2. Создать мотоцикл");
            System.out.println("3. Создать грузовик");
            System.out.println("4. Показать транспортные средства");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                break;
            }

            if (choice.equals("4")) {
                registry.listVehicles();
                continue;
            }

            VehicleFactory factory;

            switch (choice) {

                case "1":
                    factory = new CarFactory();
                    break;

                case "2":
                    factory = new MotorcycleFactory();
                    break;

                case "3":
                    factory = new TruckFactory();
                    break;

                default:
                    System.out.println("Неверный пункт меню!");
                    continue;
            }

            System.out.print("Введите модель транспортного средства: ");

            String model = scanner.nextLine().trim();

            if (model.isEmpty()) {
                System.out.println("Модель не может быть пустой!");
                continue;
            }

            Vehicle vehicle = factory.createVehicle(model);

            vehicle.startEngine();

            registry.registerVehicle(vehicle);

            System.out.println("Транспортное средство успешно зарегистрировано!");

        }

        scanner.close();

        System.out.println("Программа завершена.");

    }
}