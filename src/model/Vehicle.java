package model;

import enums.VehicleType;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Vehicle {
    protected String ownerName;
    protected String vehicleNumber;
    protected String mobileNumber;
    protected LocalDateTime entryTime;
    protected VehicleType type;

    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
        this.entryTime = LocalDateTime.now();
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public VehicleType getType() {
        return type;
    }

    public abstract double calculateFee(long durationMinutes);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle vehicle)) return false;
        return vehicleNumber.equals(vehicle.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }
}
