package TiketBooking;

public class TiketProcess {
	private int  MAX_Seats = 5;
	private Node bookedHead;
	private Node waitingHead;
	private Node waitingTail;

	public void book(String data) {
		
		if(MAX_Seats > 0)
		{
			Tiket t = new Tiket(data , "Booked...");
			Node nn = new Node(t);
			
			nn.next = bookedHead;
			bookedHead = nn;
			
			MAX_Seats--;
			System.out.println("Conformed : Tiket booked for "+t.name+". Remining Tikets "+MAX_Seats);
		}else {
			Tiket t = new Tiket(data,"Witing...");
			Node nn = new Node(t);
			
			if(waitingHead == null)
			{
				waitingHead = nn;
				waitingTail = nn;
			}else {
				waitingTail.next = nn;
				waitingTail = nn;
			}
			System.out.println("waiting List : All Tikets Booked...");
		}
	}

	public void cancel(String name) {
		
		if(bookedHead == null)
		{
			System.out.println("No Tikets Fount To Cancel...");
			return;
		}
		
		Node temp = bookedHead;
		Node previous = null;
		boolean found = false;
		
		while(temp != null)
		{
			if(temp.data.name.equals(name))
			{
				found = true;
				break;
			}
			
			previous = temp;
			temp = temp.next;
		}
		
		if(!found) {
			System.out.println("Tiket for "+name+" not found in active bookings...");
			return;
		}
		
		if(previous == null)
		{
			bookedHead = bookedHead.next;
		}else {
			previous.next = temp.next;
		}
		
		System.out.println("Cancelld : Tiket for "+name+" has been cancelld...");
		
		if(waitingHead != null)
		{
			Node promotedNode = waitingHead;
			waitingHead = waitingHead.next;
			
			if(waitingHead == null)
			{
				waitingTail = null;
			}
			
			promotedNode.data.status = "Boolked...";
			promotedNode.next = bookedHead;
			bookedHead = promotedNode;
			
			System.out.println(" Autu-Promoted :"+promotedNode.data.name+" moved from Waiting List to Booked...");
		}else {
			MAX_Seats++;
		}
	}
	

}
