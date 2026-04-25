package parking;

import java.util.Map;

import entity.ParkingSpot;
import entity.Vehicle;
import manager.ParkingManager;
import type.VehicleType;

public class ParkingLevel {

    private final int levelNumber;
    private final Map<VehicleType, ParkingManager> managers;

    public ParkingLevel(int levelNumber, Map<VehicleType, ParkingManager> managers) {
        this.levelNumber = levelNumber;
        this.managers = managers;
    }


    public boolean hasAvailability(VehicleType vehicleType) {
        ParkingManager manager = managers.get(vehicleType);
        if(manager == null){
            return false;
        }
        return manager.hasFreeSpot();
    }

    public ParkingSpot park(Vehicle vehicle){
        ParkingManager manager = managers.get(vehicle.getVehicleType());
        if(manager == null){
            throw new IllegalArgumentException("Vehicle type " + vehicle.getVehicleType() + " not supported");
        }
        return manager.park(vehicle);
    }

    public void unpark(Vehicle vehicle, ParkingSpot spot){
        ParkingManager manager = managers.get(vehicle.getVehicleType());
        if(manager != null){
            manager.unpark(spot);
        }
    }

    public int getLevelNumber() {
        return levelNumber;
    }


}
