import java.util.ArrayList;
import java.util.List;

public class VehicleRegistry {

    private static final VehicleRegistry INSTANCE =
            new VehicleRegistry();

    private final List<Vehicle> vehicles = new ArrayList<>();

    private VehicleRegistry() {
    }

    public static VehicleRegistry get() {
        return INSTANCE;
    }

    public synchronized void registerVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public synchronized void listVehicles() {

        System.out.println("\nЗарегистрированные транспортные средства:");

        if (vehicles.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }
}