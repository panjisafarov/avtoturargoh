// Bitta to'xtash joyi
public class ParkingSlot {
    int id;
    Car car;        // null bo'lsa joy bo'sh
    int inTime;     // kirish vaqti (soat)

    ParkingSlot(int id) {
        this.id = id;
    }

    boolean isFree() {
        return car == null;
    }
}
