import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import entity.ParkingSpot;
import entity.Ticket;
import entity.Vehicle;
import factory.ParkingManagerFactory;
import factory.ParkingStrategyFactory;
import manager.ParkingManager;
import parking.EntranceGate;
import parking.ExitGate;
import parking.ParkingBuilding;
import parking.ParkingLevel;
import parking.ParkingLotService;
import parkingStrategy.ParkingStrategy;
import payment.CashPaymentStrategy;
import payment.Payment;
import payment.UpiPaymentStrategy;
import pricing.CostComputation;
import pricing.FixedPricingStrategy;
import pricing.PricingStrategy;
import type.ParkingStrategyType;
import type.VehicleType;

public class ParkingLot {

    public static void main(String[] args) {
        // Factories create concrete strategy/manager implementations.
        ParkingStrategyFactory parkingStrategyFactory = new ParkingStrategyFactory();
        ParkingManagerFactory parkingManagerFactory = new ParkingManagerFactory();

        PricingStrategy pricingStrategy = new FixedPricingStrategy();
        CostComputation costComputation = new CostComputation(pricingStrategy);

        ParkingStrategy parkingStrategy = parkingStrategyFactory.getParkingStrategy(ParkingStrategyType.RANDOM);

        ParkingLevel level1 = createLevel(
                1,
                parkingManagerFactory,
                parkingStrategy,
                createSpots(1000, 3),
                createSpots(2000, 2));

        ParkingLevel level2 = createLevel(
                2,
                parkingManagerFactory,
                parkingStrategy,
                createSpots(3000, 2),
                createSpots(4000, 3));

        ParkingBuilding parkingBuilding = new ParkingBuilding(Arrays.asList(level1, level2));
        EntranceGate entranceGate = new EntranceGate();
        ExitGate exitGate = new ExitGate(costComputation);
        ParkingLotService parkingLotService = new ParkingLotService(parkingBuilding, entranceGate, exitGate);

        Vehicle bike = new Vehicle("1234", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("9999", VehicleType.FOUR_WHEELER);

        Ticket bikeTicket = parkingLotService.vehicleArrives(bike);
        Ticket carTicket = parkingLotService.vehicleArrives(car);

        if (bikeTicket != null) {
            Payment bikePayment = new UpiPaymentStrategy();
            parkingLotService.vehicleLeaves(bikeTicket, bikePayment);
        }

        if (carTicket != null) {
            Payment carPayment = new CashPaymentStrategy();
            parkingLotService.vehicleLeaves(carTicket, carPayment);
        }

        if (bikeTicket == null || carTicket == null) {
            System.out.println("Some vehicles could not be parked due to unavailability.");
        }
    }

    private static ParkingLevel createLevel(
            int levelNumber,
            ParkingManagerFactory parkingManagerFactory,
            ParkingStrategy parkingStrategy,
            List<ParkingSpot> twoWheelerSpots,
            List<ParkingSpot> fourWheelerSpots) {

        Map<VehicleType, ParkingManager> managers = new HashMap<>();
        managers.put(
                VehicleType.TWO_WHEELER,
                parkingManagerFactory.getParkingManager(VehicleType.TWO_WHEELER, twoWheelerSpots, parkingStrategy));
        managers.put(
                VehicleType.FOUR_WHEELER,
                parkingManagerFactory.getParkingManager(VehicleType.FOUR_WHEELER, fourWheelerSpots, parkingStrategy));

        return new ParkingLevel(levelNumber, managers);
    }

    private static List<ParkingSpot> createSpots(long startId, int count) {
        ParkingSpot[] spots = new ParkingSpot[count];
        for (int i = 0; i < count; i++) {
            spots[i] = new ParkingSpot(startId + i);
        }
        return Arrays.asList(spots);
    }
}
