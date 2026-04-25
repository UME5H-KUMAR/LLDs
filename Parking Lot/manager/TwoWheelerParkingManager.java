package manager;

import java.util.List;

import entity.ParkingSpot;
import parkingStrategy.ParkingStrategy;

public class TwoWheelerParkingManager extends ParkingManager {

    public TwoWheelerParkingManager(List<ParkingSpot> spots, ParkingStrategy strategy) {
        super(spots, strategy);
    }

}
