package manager;

import java.util.List;

import entity.ParkingSpot;
import parkingStrategy.ParkingStrategy;

public class FourWheelerParkingManager extends ParkingManager {

    public FourWheelerParkingManager(List<ParkingSpot> spots, ParkingStrategy strategy) {
        super(spots, strategy);
    }
}
