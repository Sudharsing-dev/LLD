package CarReselling;

import java.util.Scanner;

public class Buyer {

    private String email;
    private double wallet;
    private int password;

    private static int passCounter = 1234;

    public Buyer(String name, String email) {
        this.email = email;
        this.password = passCounter++;
        this.wallet = 0;
    }

    public String getEmail() { return email; }
    public int getPassword() { return password; }
    public void setPassword(int password) { this.password = password; }

    public double getWallet() { return wallet; }

    public void addMoney(double amount) {
        wallet += amount;
        System.out.println("Balance: " + wallet);
    }

    public void viewCars(Database db) {
        db.displayCars();
    }

    public void buyCar(Database db, int carId) {

        Car car = db.getCarById(carId);

        if (car == null) {
            System.out.println("Car not found!");
            return;
        }

        if (car.getSellerEmail().equals(this.email)) {
            System.out.println("Cannot buy your own car!");
            return;
        }

        if (wallet < car.getPrice()) {
            System.out.println("Insufficient balance!");
            return;
        }
        
        boolean paymentStatus = processPayment(car.getPrice());

        if (!paymentStatus) {
            System.out.println("Transaction failed!");
            return;
        }
        wallet -= car.getPrice();
        db.buyCar(carId);

        System.out.println("Purchased! Remaining balance: " + wallet);
    }
    
    
    public boolean processPayment(double amount) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Card Number:");
        String cardNumber = s.next();

        System.out.println("Enter PIN:");
        int pin = s.nextInt();

        if (cardNumber.length() == 16 && pin == 1234) {
            System.out.println("Payment Successful!");
            return true;
        } else {
            System.out.println("Invalid Card Details!");
            return false;
        }
    }
}