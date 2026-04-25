package parkingStrategy;

import java.util.List;

import entity.ParkingSpot;

public interface ParkingStrategy {
    ParkingSpot findSpot(List<ParkingSpot> spots);
}
