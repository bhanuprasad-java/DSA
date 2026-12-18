package PhonePayWallet;

public class Node {

	int key;
	Wallet value;
	Node next;
	
	public Node(Wallet value) {
		this.key = value.userid;
		this.value = value;
		this.next = null;
		
	}
}
