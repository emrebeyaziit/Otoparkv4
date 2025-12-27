package service;

import util.Consts;
import exception.CapacityExceededException;

public class CapacityManager {

    public void checkCapacity(int currentSize) throws CapacityExceededException {
        if (currentSize >= Consts.MAX_CAPACITY) {
            throw new CapacityExceededException("Parking Lot is FULL! Capacity limit reached.");
        }
    }
}