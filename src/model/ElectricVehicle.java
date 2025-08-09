package model;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.type = enums.VehicleType.ELECTRIC;
    }

    @Override
    public double calculateFee(long durationMinutes) {
        long hours = durationMinutes / 60;
        if (durationMinutes % 60 > 0) hours++;
        return hours * 15;  // ₹15 per hour for Electric vehicles
    }
}
