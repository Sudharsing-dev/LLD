package atm_management;

public class User {

	private Integer user_id;
	private String name;
	private String ph_no;
	static int userCounter=1;
	static int pinCounter=1234;
	
	private Account acc;
	
	public User( String name, String ph_no) {
		this.user_id = userCounter++;
		this.name = name;
		this.ph_no = ph_no;
		this.acc=new Account(pinCounter++);
	}

	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPh_no() {
		return ph_no;
	}

	public void setPh_no(String ph_no) {
		this.ph_no = ph_no;
	}

	public Account getAc_id() {
		return acc;
	}

	public void setAc_id(Account ac_id) {
		this.acc = ac_id;
	}
	
	
}
