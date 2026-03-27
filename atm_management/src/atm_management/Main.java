package atm_management;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		User user;
		Bank bank=new Bank();
		AtmServices atm = new AtmServices(bank);
		Scanner s=new Scanner(System.in);
		
		
		
		while(true) {
			System.out.println("Welcome to ATM Management");
			System.out.println("1.creating new account");
			System.out.println("2. Already have acoount");
			System.out.println("3.Delete my Account");
			System.out.println("4.Admin");
			System.out.println("5.Exit");
			
			int option=s.nextInt();
			
			switch(option){
				case 1:
					if(atm.is_working()) {
						System.out.println("Welcome to our bank!!!!!!");
						System.out.println("Are you want to create new Account? Y/N");
						String ch=s.next();
						if(ch.equalsIgnoreCase("Y")) {
							System.out.println("Enter your name:");
							String name=s.next();
							System.out.println("Enter Ph number:");
							String phNumber=s.next();
							
							User user1=new User(name,phNumber);
							bank.CustomerDetails.put(user1.getUser_id(),user1);
							System.out.println("Your Account Number :" + user1.getAc_id().getAc_no());
							System.out.println("Your Default Pin :" +user1.getAc_id().getPinNumber());
							System.out.println("you may change your pin. Are you want to change the pin? Y/N");
							
							String change=s.next();
							if(change.equalsIgnoreCase("Y")) {
								int accNo=user1.getAc_id().getAc_no();
								bank.changePin(accNo);
							}
						}
						else {
							System.out.println("Thanks you ");
						}
						
						break;
					}
					else {
						System.out.println("ATM is not working. try Again Later");
					}

				case 2:
					if(atm.is_working()) {
						il:
						while(true) {
							System.out.println("Insert your card for perform operations");
							System.out.println("Insert the card and type Y/N");
							String c=s.next();
							if(c.equalsIgnoreCase("Y")) {
								atm.cardInsert();
								System.out.println("Card Insertion Done!");
							}
							else {
								System.out.println("Your card is not inserted so now you will be exited");
								break;
							}

							
							System.out.println("If you want to do some operation please select the operation:");
							System.out.println("1.Balance Enquiry");
							System.out.println("2.Money Deposit");
							System.out.println("3.Money Withdrawal");
							System.out.println("4.Exit");
							int operation=s.nextInt();
								
							switch(operation) {
							case 1:
								System.out.println("Are you want to view the balance? Y/N");
								String balance=s.next();
								if(balance.equalsIgnoreCase("Y")) {
					
									if(atm.isCardInserted()) {
										System.out.println("enter the Acc no:");
										int AccNo=s.nextInt();
										System.out.println("enter the pin:");
										int pin=s.nextInt();
										
										if(bank.Authenticate(AccNo,pin)) {
											System.out.println("Authenticated Successfully!!!!");
											atm.getBalance(AccNo);	
										}
										else {
											System.out.println("Account not found!");
											atm.exitOperation();
										}
									}
									else {
										System.out.println("card Invalid. ThankYou!");
									}
								}
								else {
									System.out.println("Thank you!");
								}
								break;	
								
							case 2:
								System.out.println("Are you want to Deposit money? Y/N");
								String money=s.next();
								if(money.equalsIgnoreCase("Y")) {
									if(atm.isCardInserted()) {
										System.out.println("You have to authenticate first to do operation.");
										
										System.out.println("enter the Acc no:");
										int AccNo=s.nextInt();
										System.out.println("enter the pin:");
										int pin=s.nextInt();
										
										if(bank.Authenticate(AccNo, pin)) {
											System.out.println("Authenticated Successfully!!!!");
											System.out.println("Enter the Amount that you want to Deposit.");
											long depoMoney=s.nextLong();
											atm.depositMoney((double)depoMoney,AccNo);
										}
										else {
											System.out.println("Authentication failed!");
										}
																		}
									else {
										System.out.println("Insert your card to perform ATM operation");
									}
								}
								break;
								
							case 3:
								
								System.out.println("Are you want to withdraw money? Y/N");
								String strr=s.next();
								if(strr.equalsIgnoreCase("Y")) {
									if(atm.isCardInserted()) {
										
										System.out.println("You have to authenticate first to withdraw money.");
										
										System.out.println("enter the Acc no:");
										int AccNo=s.nextInt();
										System.out.println("enter the pin:");
										int pin=s.nextInt();
										
										if(bank.Authenticate(AccNo, pin)) {
											System.out.println("Authenticated Successfully!!!!");
											System.out.println("Enter the Amount that you want to withdraw.");
											double withDraw=s.nextDouble();
											atm.withDraw(AccNo,withDraw);
										}
										else {
											System.out.println("Authentication failed");
											atm.exitOperation();
											return;
										}
									}
									else {
										System.out.println("Insert Your card to perform ATM operation");
									}
								}
								break;
							case 4:
								System.out.println("Now you can eject your card. Remove card and press 'Y'");
								String remove=s.next();
								if(remove.equalsIgnoreCase("Y")) {
									System.out.println("Ejecting card Successfully. Thank you");
									atm.cardEject();
								}
								break il;
							
								default:
									System.out.println("Invalid Input");
							}
						}
						break;
					}
					else {
						System.out.println("ATM is not working. Try again later");
					}
					
				
				case 3:
					//deleting amount
					if(atm.is_working()) {
						System.out.println("Are you want to delete your account from the bank? Y/N");
						String delete=s.next();
						if(delete.equalsIgnoreCase("Y")) {

							System.out.println("You have to authenticate first to delete the Account.");
							
							System.out.println("enter the Acc no:");
							int AccNo=s.nextInt();
							System.out.println("enter the pin:");
							int pin=s.nextInt();
							
							if(bank.Authenticate(AccNo, pin)) {
								System.out.println("Authenticated Successfully!!!!");
								bank.deleteAccount(AccNo);
							}
							else {
								System.out.println("Authentication failed. Try again");
							}
						}
						else {
							System.out.println("Thank you ");
							atm.exitOperation();
						}
					
						break;
					}
					else {
						System.out.println("ATM is not working. try again later");
					}
					
				
				case 4:
					//Admin
					while(true) {
						System.out.println("If you want to do operation as Admin please Authenticate.");
						System.out.println("Are you want to Authenticate as  Admin? Y/N");
						String ad=s.next();
						if(ad.equalsIgnoreCase("Y")) {
							System.out.println("Enter the Username:");
							String userName=s.next();
							System.out.println("enter the Password: ");
							int pass=s.nextInt();
							
							if(bank.AdminAuthentication(userName,pass)) {
								System.out.println("Authentication Successfully");
								System.out.println("select the operation to do");
								System.out.println("1.Add Cash to ATM");
								System.out.println("2.turn off the ATM");
								System.out.println("3.turn on the ATM");
								System.out.println("4.Exit");
								
								int admin=s.nextInt();
								if(admin==1) {
									System.out.println("Are you want to Add cash into ATM? Y/N");
									String check=s.next();
									if(check.equalsIgnoreCase("Y")) {
										atm.addCashByAdmin();
									}
									else {
										System.out.println("Thank you");
										return;
									}
								}
								else if(admin==2){
									System.out.println("Are you want to turn off the ATM? Y/N ");
									String check=s.next();
									if(check.equalsIgnoreCase("Y")) {
										atm.turnOffAtm();
									}
									else {
										System.out.println("Thank You");
										return;
									}
								}
								else if(admin==3) {
									System.out.println("Are you want to turn On ther ATM? Y/N");
									String check=s.next();
									if(check.equalsIgnoreCase("Y")) {
										atm.turnOnAtm();
									}
									else {
										System.out.println("Thank You");
										return;
									}
								}
								else if(admin==4) {
									break;
								}
								else {
									System.out.println("Invalid Input. Try again");
									return;
								}
							}
						}
					}
					break;
					
				default:
					System.out.println("Invalid Input. Try Again");
			
					
			}
		}
	}

}
