package factory;

import parkingStrategy.ParkingStrategy;
import parkingStrategy.RandomParkingStrategy;
import type.ParkingStrategyType;

public class ParkingStrategyFactory {
    public ParkingStrategy getParkingStrategy(ParkingStrategyType parkingStrategyType){

        switch (parkingStrategyType) {
            case RANDOM:
                return new RandomParkingStrategy();
            default:
                throw new IllegalArgumentException("Invalid parking strategy type");
        }
        
    }
}
