package atm_management;

import java.util.HashMap;
import java.util.Scanner;

public class Bank {
	
	HashMap<Integer,User> CustomerDetails=new HashMap<>();
	Scanner s=new Scanner(System.in);
	
	private long b_id;
	private String Bank_name;
	private User user;
	private AtmServices atm;
	private AdminCredential adc=new AdminCredential();
	
	
	public void changePin(int acc) {
		
		for(User user: CustomerDetails.values()) {
			if(user.getAc_id().getAc_no()==acc) {
				System.out.println("enter the old pin:");
				int oldPin=s.nextInt();
				
				if(oldPin==user.getAc_id().getPinNumber()) {
					System.out.println("Enter the new Pin to set");
					int newPin=s.nextInt();
					user.getAc_id().setPinNumber(newPin);	
					System.out.println("Pin changes successfully");
					return;
				}
				else {
					System.out.println("you entered the wrong oldPin ");
				}
			}
		}
		System.out.println("You entered the wrong Acc number or Invalid number or Not found");
	}

	public boolean Authenticate(int Acc,int pin) {
		
		for(User user:CustomerDetails.values()) {
			int accTemp=user.getAc_id().getAc_no();
			int pinTemp=user.getAc_id().getPinNumber();
			if(accTemp==Acc && pinTemp==pin) {
				return true;
			}
		}
		return false;
	}
	
	public void deleteAccount(int Acc) {
		Integer userIdDelete=null;
		
		for(User user: CustomerDetails.values()) {
			if(Acc==user.getAc_id().getAc_no()) {
				userIdDelete=user.getUser_id();
			}
		}
		if(userIdDelete!=null) {
			CustomerDetails.remove(userIdDelete);
			System.out.println("Account Deleted Succesfully");
			atm.exitOperation();
		}
		else {
			System.out.println("Account not found. Try again");
			atm.exitOperation();
		}
	}
	
	public boolean AdminAuthentication(String userName,int pass) {
		if(adc.getUsername().equals(userName) && adc.getAdminPin()==pass) {
			return true;
		}
		return false;
	}
	
}
