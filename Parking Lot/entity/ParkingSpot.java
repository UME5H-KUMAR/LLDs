package entity;

public class ParkingSpot {
    private final long id;
    private boolean isFree;

    public ParkingSpot(long id) {
        this.id = id;
        this.isFree = true;
    }

    public long getId() {
        return id;
    }

    public void occupySpot() {
        this.isFree = false;
    }

    public void freeSpot() {
        this.isFree = true;
    }

    public boolean isSpotFree() {
        return isFree;
    }

}
