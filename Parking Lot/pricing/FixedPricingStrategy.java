package pricing;

import entity.Ticket;
import type.VehicleType;

public class FixedPricingStrategy implements PricingStrategy {

    @Override
    public double calculate(Ticket ticket) {
        if (ticket.getVehicle().getVehicleType() == VehicleType.TWO_WHEELER) {
            return 20;
        } else {
            return 40;
        }
    }
}
