package PhonePayWallet;

public class Wallet {

	private static int idCounter = 101;
	String username;
	int userid;
	double balence;
	
	public Wallet(String username ) {
		this.username = username;
		this.userid = idCounter;
		this.balence = 0.00;
		
		idCounter++;
	}
	
	@Override
	public String toString() {
		return "UserID : "+userid+" |UserName : "+username+" |Balence : "+balence;
	}
}
