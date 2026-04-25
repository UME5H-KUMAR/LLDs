package pricing;

import entity.Ticket;

public interface PricingStrategy {

    double calculate(Ticket ticket);
}
