package BrowserHistory;

public class BrowserHistory {

	private Node current;
	
	public BrowserHistory() {
		this.current = null;
	}
	
	public void search(String website) {
		
		Node nn = new Node(website);
		
		if(current == null)
		{
			current = nn;
			return;
		}
		
		current.next = nn;
		nn.prev = current;
		
		current = nn;
	}

	public void refresh() {
		
		if(current == null)
		{
			System.out.println("No websites Present...");
			return;
		}
		System.out.println("The Current Website : "+current.website);
	}

	public void previousweb() {
		
		if(current.prev == null || current == null)
		{
			System.out.println("No Backword history avilable.");
			return;
		}
		
		current = current.prev;
	}

	public void nextweb() {
		
		if(current == null || current.next == null )
		{
			System.out.println("This is the Last Node...");
			return;
		}
		
		current = current.next;
	}
	

}


