// Avtoturargohni boshqarish tizimi
// Talaba: Safarov Panji, DI-223 guruh
public class Main {
    public static void main(String[] args) {
        Parking parking = new Parking(3);   // 3 ta joy

        parking.park(new Car("01A123BC"), 9);
        parking.park(new Car("30B456DE"), 10);
        parking.showFree();

        parking.park(new Car("40C789FG"), 11);
        parking.park(new Car("50D000HH"), 11);   // joy yo'q
        parking.showFree();

        parking.leave("01A123BC", 12);
        parking.leave("30B456DE", 15);
        parking.showFree();
    }
}
