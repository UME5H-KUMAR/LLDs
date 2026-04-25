package parking;

import java.util.List;

import entity.ParkingSpot;
import entity.Ticket;
import entity.Vehicle;

public class ParkingBuilding {
    
    private final List<ParkingLevel> levels;


    public ParkingBuilding(List<ParkingLevel> levels) {
        this.levels = levels;
    }

    public Ticket allocate(Vehicle vehicle) {
        for(ParkingLevel level: levels) {
            if(level.hasAvailability(vehicle.getVehicleType())){
                ParkingSpot spot= level.park(vehicle);
                if(spot!= null){
                    Ticket ticket= new Ticket(vehicle, level, spot);
                    System.out.println("Parking allocated at level: " + level.getLevelNumber()
                            + " and spot number: " + spot.getId());
                    return ticket;
                }
            }
        }
        return null;
    }

    public void release(Ticket ticket) {
        ParkingLevel level = ticket.getParkingLevel();
        ParkingSpot spot = ticket.getParkingSpot();
        level.unpark(ticket.getVehicle(), spot);
    }
}
