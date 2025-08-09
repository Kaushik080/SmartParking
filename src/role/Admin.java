package role;

import service.ParkingLotManager;
import enums.VehicleType;
import model.Vehicle;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class Admin implements Role {
    private final ParkingLotManager manager;

    public Admin(ParkingLotManager manager) {
        this.manager = manager;
    }

    @Override
    public void showMenu() {
        System.out.println("\n[Admin Menu]");
        System.out.println("- Total Vehicles Parked: " + manager.getTotalParkedCount());
        System.out.println("- Electric Vehicles: " + manager.getVehicleCountByType(VehicleType.ELECTRIC));
        System.out.println("- 2-Wheelers > 3 hours: " + manager.countVehiclesParkedMoreThanHours(3, VehicleType.TWO_WHEELER));
    }

    public void showAllParkedVehicles() {
        List<Vehicle> vehicles = manager.getCurrentlyParkedVehicles();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
        System.out.println("Vehicles currently parked:");
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
        } else {
            int i = 1;
            for (Vehicle v : vehicles) {
                System.out.printf("%d. %s (%s) - Since: %s%n",
                        i++, v.getVehicleNumber(), v.getType().name().replace("_", ""),
                        v.getEntryTime().format(timeFormatter));
            }
        }
    }
}
