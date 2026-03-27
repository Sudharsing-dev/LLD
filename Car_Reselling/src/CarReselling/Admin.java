package CarReselling;

import java.util.Scanner;

public class Admin {

    Scanner s = new Scanner(System.in);
    Database db;

    public Admin(Database db) {
        this.db = db;
    }

    public boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(regex);
    }

    public void register() {

        System.out.println("Enter name:");
        String name = s.next();

        String email;

        while (true) {
            System.out.println("Enter email:");
            email = s.next().toLowerCase();

            if (!isValidEmail(email)) {
                System.out.println("Invalid email!");
            }
            else if (db.AuthDetails.containsKey(email)) {
                System.out.println("Email already exists!");
            }
            else break;
        }

        Buyer buyer = new Buyer(name, email);

        db.AuthDetails.put(email, buyer.getPassword());
        db.BuyerDetails.put(email, buyer);

        System.out.println("Registered! Password: " + buyer.getPassword());
    }

    public boolean login(String email, int pass) {
        return db.AuthDetails.containsKey(email) &&
               db.AuthDetails.get(email).equals(pass);
    }
}