package parkingStrategy;

import java.util.List;

import entity.ParkingSpot;

public class RandomParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots) {
        for (ParkingSpot spot : spots) {
            if (spot.isSpotFree()) {
                return spot;
            }
        }
        return null; 
    }

}
