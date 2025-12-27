package model;

public class ParkingSlot {
    private String slotId;
    private boolean isOccupied;

    public ParkingSlot(String slotId) {
        this.slotId = slotId;
        this.isOccupied = false;
    }

    public String getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }
}