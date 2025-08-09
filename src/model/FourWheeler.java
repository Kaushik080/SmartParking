package model;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.type = enums.VehicleType.FOUR_WHEELER;
    }

    @Override
    public double calculateFee(long durationMinutes) {
        long hours = durationMinutes / 60;
        if (durationMinutes % 60 > 0) hours++;
        return hours * 20;  // ₹20 per hour for FourWheelers
    }
}
