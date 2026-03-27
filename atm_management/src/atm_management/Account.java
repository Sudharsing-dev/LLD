package atm_management;

public class Account {
	
	static int AccountCounter=12323;
	private int Ac_no;
	private int pinNumber;
	private double balance;
	
	public Account(int pinNumber) {
		this.balance=0;
		this.pinNumber=pinNumber;
		Ac_no=AccountCounter++;
	}

	public static int getAccountCounter() {
		return AccountCounter;
	}

	public static void setAccountCounter(int accountCounter) {
		AccountCounter = accountCounter;
	}

	public int getAc_no() {
		return Ac_no;
	}

	public void setAc_no(int ac_no) {
		Ac_no = ac_no;
	}

	public int getPinNumber() {
		return pinNumber;
	}

	public void setPinNumber(int pinNumber) {
		this.pinNumber = pinNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void changePin(int accNo) {
		
	}
	
}
