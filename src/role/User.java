package role;

import service.ParkingLotManager;
import model.Vehicle;

import java.util.List;

public class User implements Role {
    private final ParkingLotManager manager;
    private final String mobileNumber;

    public User(ParkingLotManager manager, String mobileNumber) {
        this.manager = manager;
        this.mobileNumber = mobileNumber;
    }

    @Override
    public void showMenu() {
        System.out.println("\n[User Menu]");
        System.out.println("View your parking history:");
        List<Vehicle> history = manager.getParkingHistoryByMobile(mobileNumber);
        if (history.isEmpty()) {
            System.out.println("No parking history found for mobile number: " + mobileNumber);
        } else {
            history.forEach(v -> System.out.printf("%s - %s%n", v.getVehicleNumber(), v.getEntryTime()));
        }
    }
}
