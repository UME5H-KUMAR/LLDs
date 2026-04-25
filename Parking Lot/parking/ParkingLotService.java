package parking;

import entity.Ticket;
import entity.Vehicle;
import payment.Payment;

public class ParkingLotService {
    private final ParkingBuilding parkingBuilding;
    private final EntranceGate entranceGate;
    private final ExitGate exitGate;

    public ParkingLotService(ParkingBuilding parkingBuilding, EntranceGate entranceGate, ExitGate exitGate) {
        this.parkingBuilding = parkingBuilding;
        this.entranceGate = entranceGate;
        this.exitGate = exitGate;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entranceGate.enter(parkingBuilding, vehicle);
    }

    public void vehicleLeaves(Ticket ticket, Payment payment) {
        exitGate.completeExit(parkingBuilding, ticket, payment);
    }
}
