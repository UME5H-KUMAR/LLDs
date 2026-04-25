package parking;

import entity.Ticket;
import payment.Payment;
import pricing.CostComputation;

public class ExitGate {

    private final CostComputation costComputation;
    public ExitGate(CostComputation costComputation) {
        this.costComputation = costComputation;
    }

    public void completeExit(ParkingBuilding parkingBuilding, Ticket ticket, Payment payment) {
        
        double amount= calculateAmount(ticket);

        boolean paymentSuccess= payment.pay(amount);
        if(!paymentSuccess){
            throw new RuntimeException("Payment failed. Exit Denied.");
        }

        parkingBuilding.release(ticket);
        System.out.println("Exit successful for vehicle: " + ticket.getVehicle().getVehicleNumber());
        
    }

    public double calculateAmount(Ticket ticket) {
        return costComputation.compute(ticket);
    }

}
