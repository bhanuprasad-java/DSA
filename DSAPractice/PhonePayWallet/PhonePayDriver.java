package PhonePayWallet;

public class PhonePayDriver {

	public static void main(String[] args) {
		
		PhonePay p = new PhonePay();
		
		
		p.createAccount("Ramu");
		p.createAccount("Somu");
		p.createAccount( "Ramu");
		p.createAccount("Sowmya");
		p.createAccount("Somu");
		
		System.out.println();
		System.out.println();
		
		p.SearchByName("Ramu");
		System.out.println();
		System.out.println();
		p.depositMoney(101,5000);
		System.out.println();
		System.out.println();
		
		p.display();
		System.out.println();
		System.out.println();
		
		p.transferMoney(101 , 104 , 3000);
		
	}
}
