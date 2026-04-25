package parking;

import entity.Ticket;
import entity.Vehicle;

public class EntranceGate {

    public Ticket enter(ParkingBuilding building,Vehicle vehicle) {
        
        return  building.allocate(vehicle);
    }

}
