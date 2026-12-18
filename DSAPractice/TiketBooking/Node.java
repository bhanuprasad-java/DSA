package TiketBooking;

public class Node {

	Node next;
	Tiket data;
	
	public Node(Tiket data) {
		this.data = data;
		this.next = null;
	}

}
