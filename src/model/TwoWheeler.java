package model;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.type = enums.VehicleType.TWO_WHEELER;
    }

    @Override
    public double calculateFee(long durationMinutes) {
        long hours = durationMinutes / 60;
        if (durationMinutes % 60 > 0) hours++;
        return hours * 10;  // ₹10 per hour for TwoWheelers
    }
}
