package CarReselling;

import java.util.*;

public class Database {

    HashMap<String, Integer> AuthDetails = new HashMap<>();
    HashMap<String, Buyer> BuyerDetails = new HashMap<>();
    List<Car> cars = new ArrayList<>();

    private static long carIdCounter = 1;

    public long generateCarId() {
        return carIdCounter++;
    }

    public void addCar(Car car) {
        car.setCar_id(generateCarId());
        cars.add(car);
    }

    public void displayCars() {
        if (cars.isEmpty()) {
            System.out.println("No cars available");
            return;
        }

        for (Car c : cars) {
            System.out.println(
                c.getCar_id() + " | " +
                c.getBrand() + " | " +
                c.getPrice() + " | " +
                c.getFuelType() + " | " +
                c.getCondition() + " | " +
                c.getUsedYears() + " | Seller: " + c.getSellerEmail()
            );
        }
    }

    public Car getCarById(int id) {
        for (Car c : cars) {
            if (c.getCar_id() == id) return c;
        }
        return null;
    }

    public boolean removeCar(int id) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getCar_id() == id) {
                cars.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean buyCar(int id) {
        return removeCar(id);
    }

    public void searchByBrand(String brand) {
        boolean found = false;
        for (Car c : cars) {
            if (c.getBrand().equalsIgnoreCase(brand)) {
                printCar(c);
                found = true;
            }
        }
        if (!found) System.out.println("No cars found");
    }

    public void searchByPrice(double min, double max) {
        boolean found = false;
        for (Car c : cars) {
            if (c.getPrice() >= min && c.getPrice() <= max) {
                printCar(c);
                found = true;
            }
        }
        if (!found) System.out.println("No cars found");
    }

    public void searchByFuel(String fuel) {
        boolean found = false;
        for (Car c : cars) {
            if (c.getFuelType().equalsIgnoreCase(fuel)) {
                printCar(c);
                found = true;
            }
        }
        if (!found) System.out.println("No cars found");
    }

    public void searchByCondition(String condition) {
        boolean found = false;
        for (Car c : cars) {
            if (c.getCondition().equalsIgnoreCase(condition)) {
                printCar(c);
                found = true;
            }
        }
        if (!found) System.out.println("No cars found");
    }

    private void printCar(Car c) {
        System.out.println(
            c.getCar_id() + " | " +
            c.getBrand() + " | " +
            c.getPrice() + " | " +
            c.getFuelType() + " | " +
            c.getCondition()
        );
    }
}