package manager;

import java.util.List;

import entity.ParkingSpot;
import entity.Vehicle;
import parkingStrategy.ParkingStrategy;

public abstract class ParkingManager {

    protected final List<ParkingSpot> spots;
    protected final ParkingStrategy strategy;

    public ParkingManager(List<ParkingSpot> spots, ParkingStrategy strategy) {
        this.spots = spots;
        this.strategy = strategy;
    }

    public boolean hasFreeSpot() {
        return spots.stream().anyMatch(ParkingSpot::isSpotFree);
    }

    public ParkingSpot park(Vehicle vehicle) {
        ParkingSpot spot= strategy.findSpot(spots);
        if(spot != null){
            spot.occupySpot();
            return spot;
        }
        return null;
    }

    public void unpark(ParkingSpot spot){
        spot.freeSpot();
    }

}
