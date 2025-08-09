import model.*;
import enums.VehicleType;
import exception.*;
import service.ParkingLotManager;

import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkingLotManager manager = new ParkingLotManager();
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. Show Vehicles Currently Parked");
            System.out.println("4. Admin Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input, try again.");
                continue;
            }

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter owner name (alphabets only): ");
                        String owner = scanner.nextLine();

                        System.out.print("Enter vehicle number (XX00XX0000): ");
                        String vehicleNo = scanner.nextLine().toUpperCase();

                        System.out.print("Enter mobile number (10 digits): ");
                        String mobile = scanner.nextLine();

                        System.out.print("Enter vehicle type (1: TwoWheeler, 2: FourWheeler, 3: Electric): ");
                        int typeChoice = Integer.parseInt(scanner.nextLine());

                        VehicleType type = switch (typeChoice) {
                            case 1 -> VehicleType.TWO_WHEELER;
                            case 2 -> VehicleType.FOUR_WHEELER;
                            case 3 -> VehicleType.ELECTRIC;
                            default -> throw new IllegalArgumentException("Invalid vehicle type");
                        };

                        Vehicle vehicle = switch (type) {
                            case TWO_WHEELER -> new TwoWheeler(owner, vehicleNo, mobile);
                            case FOUR_WHEELER -> new FourWheeler(owner, vehicleNo, mobile);
                            case ELECTRIC -> new ElectricVehicle(owner, vehicleNo, mobile);
                        };

                        int slot = manager.parkVehicle(vehicle);
                        System.out.printf("Vehicle added: %s | Slot: P%d | Entry Time: %s%n",
                                vehicleNo, slot, vehicle.getEntryTime().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                    }
                    case 2 -> {
                        System.out.print("Enter vehicle number to unpark: ");
                        String vehicleNo = scanner.nextLine().toUpperCase();

                        Duration duration = manager.getParkingDuration(vehicleNo);
                        double fee = manager.unparkVehicle(vehicleNo);

                        long hours = duration.toHours();
                        long mins = duration.toMinutesPart();

                        System.out.printf("Vehicle exited: %s | Duration: %d hour%s %d mins | Fee: ₹%.0f%n",
                                vehicleNo, hours, hours != 1 ? "s" : "", mins, fee);
                    }
                    case 3 -> {
                        System.out.println("\nVehicles currently parked:");
                        List<Vehicle> parked = manager.getCurrentlyParkedVehicles();

                        if (parked.isEmpty()) {
                            System.out.println("No vehicles parked.");
                        } else {
                            int i = 1;
                            for (Vehicle v : parked) {
                                String formattedTime = v.getEntryTime().format(timeFormatter);
                                System.out.printf("%d. %s (%s) - Since: %s%n",
                                        i++, v.getVehicleNumber(), v.getType().name().replace("_", ""), formattedTime);
                            }
                        }
                    }
                    case 4 -> {
                        System.out.println("\n[Admin Report]");
                        System.out.println("- Total Vehicles Parked: " + manager.getTotalParkedCount());
                        System.out.println("- Electric Vehicles: " + manager.getVehicleCountByType(VehicleType.ELECTRIC));
                        System.out.println("- 2-Wheelers > 3 hours: " + manager.countVehiclesParkedMoreThanHours(3, VehicleType.TWO_WHEELER));
                    }
                    case 5 -> {
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (InvalidVehicleNumberException | InvalidMobileNumberException | ParkingLotFullException |
                     VehicleNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
