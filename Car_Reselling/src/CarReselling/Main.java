package CarReselling;

import java.util.Scanner;

public class Main {

    static int getInt(Scanner s) {
        while (true) {
            try { return s.nextInt(); }
            catch (Exception e) {
                System.out.println("Invalid number!");
                s.next();
            }
        }
    }

    static double getDouble(Scanner s) {
        while (true) {
            try { return s.nextDouble(); }
            catch (Exception e) {
                System.out.println("Invalid number!");
                s.next();
            }
        }
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        Database db = new Database();
        Admin admin = new Admin(db);
        Seller seller = new Seller();

        while (true) {
        	System.out.println("Car Reselling System");
            System.out.println("\n1.Register\n2.Login\n3.Exit");
            int op = getInt(s);

            if (op == 1) admin.register();

            else if (op == 2) {

                System.out.println("Enter email:");
                String email = s.next().toLowerCase();

                System.out.println("Enter password:");
                int pass = getInt(s);

                if (!admin.login(email, pass)) {
                    System.out.println("Login failed!");
                    continue;
                }

                Buyer buyer = db.BuyerDetails.get(email);

                System.out.println("1.Buyer\n2.Seller");
                int role = getInt(s);

                if (role == 1) {

                    while (true) {
                        System.out.println("\n1.View\n2.Buy\n3.Add Money\n4.Search\n5.Exit");
                        int ch = getInt(s);

                        if (ch == 1) buyer.viewCars(db);

                        else if (ch == 2) {
                            System.out.println("Enter id:");
                            buyer.buyCar(db, getInt(s));
                        }

                        else if (ch == 3) {
                            System.out.println("Amount:");
                            buyer.addMoney(getDouble(s));
                        }

                        else if (ch == 4) {
                            System.out.println("1.Brand 2.Price");
                            int c = getInt(s);

                            if (c == 1) {
                                System.out.println("Brand:");
                                db.searchByBrand(s.next());
                            } else {
                                System.out.println("Min Max:");
                                db.searchByPrice(getDouble(s), getDouble(s));
                            }
                        }

                        else break;
                    }
                }

                else {

                    while (true) {
                        System.out.println("\n1.Sell\n2.View\n3.Remove\n4.Exit");
                        int ch = getInt(s);

                        if (ch == 1) {
                            Car car = new Car();

                            System.out.println("Brand:");
                            car.setBrand(s.next());

                            System.out.println("Price:");
                            car.setPrice(getDouble(s));

                            System.out.println("Fuel (petrol):");
                            car.setFuelType(s.next());

                            System.out.println("Condition:(good,average)");
                            car.setCondition(s.next());

                            System.out.println("Years:");
                            car.setUsedYears(getInt(s));

                            car.setSellerEmail(email);

                            seller.sellCar(db, car);
                        }

                        else if (ch == 2) seller.viewCars(db);

                        else if (ch == 3) {
                            System.out.println("Enter id:");
                            seller.removeCar(db, getInt(s));
                        }

                        else break;
                    }
                }
            }

            else break;
        }

        s.close();
    }
}