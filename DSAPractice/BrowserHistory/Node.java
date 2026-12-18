package BrowserHistory;

public class Node {

	String website;
	Node next;
	Node prev;
	
	public Node(String website) {
		this.website = website;
		this.next = null;
		this.prev = null;
	}
}
