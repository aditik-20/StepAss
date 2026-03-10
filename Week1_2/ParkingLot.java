import java.util.*;

class ParkingLot {

    String[] spots = new String[500];

    public int parkVehicle(String plate) {

        int hash = Math.abs(plate.hashCode()) % spots.length;

        while (spots[hash] != null) {
            hash = (hash + 1) % spots.length;
        }

        spots[hash] = plate;
        return hash;
    }

    public void exitVehicle(String plate) {

        for (int i = 0; i < spots.length; i++) {
            if (plate.equals(spots[i])) {
                spots[i] = null;
                break;
            }
        }
    }
}