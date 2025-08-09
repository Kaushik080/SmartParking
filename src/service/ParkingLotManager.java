package service;

import model.Vehicle;
import enums.VehicleType;
import exception.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingLotManager {
    private static final int MAX_SLOTS = 50;
    private final Queue<Integer> availableSlots = new LinkedList<>();
    private final Map<String, Vehicle> parkedVehicles = new HashMap<>();
    private final Map<String, Integer> vehicleSlotMap = new HashMap<>();
    private final List<Vehicle> parkingHistory = new ArrayList<>();

    public ParkingLotManager() {
        for (int i = 1; i <= MAX_SLOTS; i++) {
            availableSlots.offer(i);
        }
    }

    public int parkVehicle(Vehicle vehicle) throws ParkingLotFullException, InvalidVehicleNumberException, InvalidMobileNumberException {
        validateVehicle(vehicle);
        if (parkedVehicles.containsKey(vehicle.getVehicleNumber()))
            throw new IllegalArgumentException("Vehicle already parked");

        if (availableSlots.isEmpty()) throw new ParkingLotFullException("Parking lot is full");

        int assignedSlot = availableSlots.poll();
        parkedVehicles.put(vehicle.getVehicleNumber(), vehicle);
        vehicleSlotMap.put(vehicle.getVehicleNumber(), assignedSlot);
        parkingHistory.add(vehicle);
        return assignedSlot;
    }

    public double unparkVehicle(String vehicleNumber) throws VehicleNotFoundException {
        Vehicle vehicle = parkedVehicles.remove(vehicleNumber);
        if (vehicle == null) throw new VehicleNotFoundException("Vehicle not found");

        int slot = vehicleSlotMap.remove(vehicleNumber);
        availableSlots.offer(slot);

        long durationMinutes = Duration.between(vehicle.getEntryTime(), LocalDateTime.now()).toMinutes();
        return vehicle.calculateFee(durationMinutes);
    }

    public Duration getParkingDuration(String vehicleNumber) throws VehicleNotFoundException {
        Vehicle vehicle = parkedVehicles.get(vehicleNumber);
        if (vehicle == null) throw new VehicleNotFoundException("Vehicle not found");
        return Duration.between(vehicle.getEntryTime(), LocalDateTime.now());
    }

    public List<Vehicle> getCurrentlyParkedVehicles() {
        return new ArrayList<>(parkedVehicles.values());
    }

    public int getTotalParkedCount() {
        return parkingHistory.size();
    }

    public int getVehicleCountByType(VehicleType type) {
        return (int) parkingHistory.stream()
                .filter(v -> v.getType() == type)
                .count();
    }

    public int countVehiclesParkedMoreThanHours(int hours, VehicleType type) {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(hours);
        return (int) parkedVehicles.values().stream()
                .filter(v -> v.getType() == type && v.getEntryTime().isBefore(cutoff))
                .count();
    }

    private void validateVehicle(Vehicle vehicle) throws InvalidVehicleNumberException, InvalidMobileNumberException {
        if (!vehicle.getOwnerName().matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Invalid owner name");
        if (!vehicle.getVehicleNumber().matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}"))
            throw new InvalidVehicleNumberException("Invalid vehicle number format");
        if (!vehicle.getMobileNumber().matches("\\d{10}"))
            throw new InvalidMobileNumberException("Invalid mobile number");
    }

    public List<Vehicle> getParkingHistoryByMobile(String mobileNumber) {
        return parkingHistory.stream()
                .filter(v -> v.getMobileNumber().equals(mobileNumber))
                .toList();
    }

}
