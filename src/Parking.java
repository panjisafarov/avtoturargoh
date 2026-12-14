// Avtoturargoh
public class Parking {
    ParkingSlot[] slots;
    int pricePerHour = 5000;

    Parking(int size) {
        slots = new ParkingSlot[size];
        for (int i = 0; i < size; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }
    }

    // Avtomobilni bo'sh joyga qo'yish
    void park(Car car, int inTime) {
        for (ParkingSlot s : slots) {
            if (s.isFree()) {
                s.car = car;
                s.inTime = inTime;
                System.out.println(car.number + " -> " + s.id + "-joy, kirish: " + inTime + ":00");
                return;
            }
        }
        System.out.println(car.number + " uchun bo'sh joy yo'q");
    }

    // Avtomobil chiqib ketadi va narx hisoblanadi
    void leave(String number, int outTime) {
        for (ParkingSlot s : slots) {
            if (!s.isFree() && s.car.number.equals(number)) {
                int hours = outTime - s.inTime;
                int price = hours * pricePerHour;
                System.out.println(number + " chiqdi, chiqish: " + outTime + ":00, "
                        + hours + " soat, narx: " + price + " so'm");
                s.car = null;
                return;
            }
        }
        System.out.println(number + " topilmadi");
    }

    // Bo'sh joylarni ko'rsatish
    void showFree() {
        String free = "";
        for (ParkingSlot s : slots) {
            if (s.isFree()) {
                free += s.id + " ";
            }
        }
        System.out.println("Bo'sh joylar: " + (free.isEmpty() ? "yo'q" : free));
    }
}
