package CarReselling;

public class Seller {

    public void sellCar(Database db, Car car) {
        db.addCar(car);
        System.out.println("Car added!");
    }

    public void removeCar(Database db, int id) {
        if (db.removeCar(id)) {
            System.out.println("Removed!");
        } else {
            System.out.println("Car not found!");
        }
    }

    public void viewCars(Database db) {
        db.displayCars();
    }
}