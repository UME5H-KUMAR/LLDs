package factory;

import java.util.List;

import entity.ParkingSpot;
import manager.FourWheelerParkingManager;
import manager.ParkingManager;
import manager.TwoWheelerParkingManager;
import parkingStrategy.ParkingStrategy;
import type.VehicleType;

public class ParkingManagerFactory {

    public ParkingManager getParkingManager(VehicleType vehicleType, List<ParkingSpot> spots, ParkingStrategy parkingStrategy) {
        switch (vehicleType) {
            case TWO_WHEELER:
                return new TwoWheelerParkingManager(spots, parkingStrategy);
            case FOUR_WHEELER:
                return new FourWheelerParkingManager(spots, parkingStrategy);
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
