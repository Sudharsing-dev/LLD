package atm_management;

import java.util.Scanner;

public class AtmServices {
	Scanner s=new Scanner(System.in);
	private long Atm_id;
	private double cashAvailable;
	private boolean is_working;
	static boolean isCardInserted=false;
	
	
	Bank bank;
	User user1;
	
	public AtmServices( double cashAvailable, boolean is_working, Bank bank) {
		this.cashAvailable += cashAvailable;
		this.is_working = is_working;
		this.bank = bank;
	}


	public AtmServices() {
		// TODO Auto-generated constructor stub
	}


	public long getAtm_id() {
		return Atm_id;
	}


	public void setAtm_id(long atm_id) {
		Atm_id = atm_id;
	}


	public double getCashAvailable() {
		return cashAvailable;
	}


	public void setCashAvailable(double cashAvailable) {
		this.cashAvailable = cashAvailable;
	}


	public boolean isIs_working() {
		return is_working;
	}


	public void setIs_working(boolean is_working) {
		this.is_working = is_working;
	}


	public Bank getBank() {
		return bank;
	}


	public void setBank(Bank bank) {
		this.bank = bank;
	}
	
	public void getBalance(int Acc) {
		for(User user1:bank.CustomerDetails.values()) {
			if(user1.getAc_id().getAc_no()==Acc) {
				double balTemp=user1.getAc_id().getBalance();
				System.out.println( balTemp);
				exitOperation();
				return;
			}
		}
		System.out.println("Account not found!");
		exitOperation();
		
	}
	
	public void depositMoney(double money,int AccNo) {
		for(User user1:bank.CustomerDetails.values()) {
			if(user1.getAc_id().getAc_no()==AccNo) {
				user1.getAc_id().setBalance(money);
				System.out.println("Rupees "+money+" Deposited Successfully");
				exitOperation();
				return;
			}
		}
		System.out.println("Account not found");
		exitOperation();
	}
	
	public AtmServices(Bank bank) {
		super();
		this.bank = bank;
	}


	public void withDraw(int Acc, double amount) {
		for(User user1:bank.CustomerDetails.values()) {
			if(user1.getAc_id().getAc_no()==Acc) {
				
				if(amount > cashAvailable) {
					System.out.println("ATM doesnot have much Amount for your given");
					exitOperation();
					return;
				}
				
				else if(user1.getAc_id().getBalance()>=amount) {
					double balance=user1.getAc_id().getBalance();
					user1.getAc_id().setBalance(balance-amount);
					System.out.println("Rupees" +amount+" WithDraw Successfully");
					exitOperation();
					return;
				}
				else {
					System.out.println("Insufficient balance!");
					exitOperation();
					return;
				}
			}
		}
		System.out.println("Account not found.");
		exitOperation();

	}
	
	public void cardInsert() {
		isCardInserted=!isCardInserted;
	}
	
	public boolean isCardInserted() {
		return isCardInserted;
	}
	
	public void cardEject() {
		isCardInserted=!isCardInserted;
	}
	
	public void exitOperation() {
		System.out.println("Now you will be exited. so Remove your card and press Y/N");
		String remove=s.next();
		if(remove.equalsIgnoreCase("Y")) {
			cardEject();
			System.out.println("Card Removed");
		}
		else {
			System.out.println("you will be Exited from this phase");
		}
	}
	
	public void addCashByAdmin() {
		System.out.println("Enter the Amount you want to Add:");
		long cash=s.nextLong();
		cashAvailable+=(double)cash;
		System.out.println("Cash Added Successfully");
	}
	
	public void turnOffAtm() {
		is_working=false;
		System.out.println("Turn off Successfully");
	}
	
	public void turnOnAtm() {
		is_working=true;
		System.out.println("turn On Successfully");
	}
	
	public boolean is_working() {
		
		if(is_working) {
			return true;
		}
		return false;
	}
	
}
