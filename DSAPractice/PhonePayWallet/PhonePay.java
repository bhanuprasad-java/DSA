package PhonePayWallet;

public class PhonePay {

	private Node[] bukets;
	
	public PhonePay() {
		this.bukets = new Node[10];
	}
	
	public int getIndex(int key) {
		return Math.abs(key) % bukets.length;
		
	}

	public void createAccount(String username) {
		
		
		Wallet w = new Wallet(username);
		Node nn = new Node(w);
		
		int index = getIndex(w.userid);
		
		nn.next = bukets[index];
		bukets[index] = nn;
		
		System.out.println("Account creadited: "+w);
	}

	private Wallet findWalletById(int userid)
	{
		int index = getIndex(userid);
		Node temp = bukets[index];
		
		while(temp != null)
		{
			if(temp.key == userid)
			{
				return temp.value;
			}
			temp = temp.next;
		}
		return null;
	}
	
	public void SearchByName(String username)
	{
		boolean found = false;
		System.out.println("---Search Results "+username+" ---");
		
		for(int i = 0 ; i < bukets.length ; i++)
		{
			Node temp = bukets[i];
			
			while(temp != null)
			{
				if(temp.value.username.equals(username))
				{
					System.out.println(temp.value);
					found = true;
				}
				temp = temp.next;
			}
		}
			if(!found)
			{
				System.out.println("There Are No Accounts Found with usename :"+username);
			}
	}
	public void depositMoney(int userid, double money) {
		
		if(money <= 0)
		{
			System.out.println("Deposit amount must be Greater Then Zero...");
			return;
		}
		
		Wallet w = findWalletById(userid);
		
		if(w == null)
		{
			System.out.println("Account not found for UserId : "+userid);
			return;
		}
		
		w.balence += money;
		System.out.println(money+" Credited "+w.username+" (ID : "+userid+ " ) Balece = "+w.balence);
		
	}

	public void display() {
		
		System.out.println("--- ALL THE ACCOUNTS---");
		
		for(int i = 0 ; i < bukets.length ; i++)
		{
			Node temp = bukets[i];
			
			while(temp != null)
			{
				System.out.println(temp.value);
				temp = temp.next;
			}
		}
	}

	public void transferMoney(int fromId, int toId, int money) {
		
		if(money <= 0)
		{
			System.out.println("The Enterd Amount Should Be greater Then Zero...");
			return;
		}
		
		if(fromId == toId)
		{
			System.out.println("Money Can't transfer To Same Account...");
		}
		
		Wallet sender = findWalletById(fromId);
		Wallet reciver = findWalletById(toId);
		
		if(sender == null || reciver == null)
		{
			System.out.println("Invalid Sender or Reciver userId");
		}
		
		if(sender.balence < money)
		{
			System.out.println("Insufficinet Bank Balence...");
		}
		
		sender.balence -= money;
		reciver.balence += money;
		
		System.out.println("Tranferred "+money+" from "+sender.username+" ID: ( "+fromId+" ) To "+reciver.username+" ID: ( "+toId+" ) Secsessfully...");
			
	}	

}
