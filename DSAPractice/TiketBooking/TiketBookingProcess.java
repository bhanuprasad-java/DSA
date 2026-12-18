package TiketBooking;

public class TiketBookingProcess {
	private int MAX_Seats = 5;
	Node bookedHead;
	Node waitingHead;
	Node waitingTail;
	
	public TiketBookingProcess() {
		this.bookedHead = null;
		this.waitingHead = null;
		this.waitingTail = null;
	}

	public void booktiket(String name) {
		
		Tiket t = new Tiket(name,"Booked...");
		
		if(MAX_Seats != 0)
		{
			Node nn = new Node(t);
			
			nn.next = bookedHead;
			bookedHead = nn;
			MAX_Seats--;
			System.out.println("The Tiket Is Booked :\n"+t.name+"'s Tiket Is Booked Secsesfully...\n");
		}else {
			
			Node nn = new Node(t);
			
			if(waitingHead != null) {
				waitingTail.next = nn;
				waitingTail = nn;
			}else {
				waitingHead = nn;
				waitingTail = nn;
			}
			
			System.out.println("The Tikets Are Booked Full : \n"+t.name+"'s Tiket is In Waiting List...\n");
		}
	}

	public void cancelTiket(String name) {
		
		if( bookedHead == null)
		{
			System.out.println("There Are No Tikets Booked Cancel...");
		}
		
		boolean canceld = false;
		
		Node temp = bookedHead;
		Node previous = null;
		
		while(temp != null)
		{
			if(temp.data.name == name)
			{
				System.out.println("\nThe "+name+"'s Tiket Is Cancelld Secsesfully...");
				canceld = true;
				break;
			}
			previous = temp;
			temp = temp.next;
		
		}
		
		if(!canceld)
		{
			System.out.println("\nThe "+name+"'s is not present...");
			return;
		}
		
		if(previous == null)
		{
			bookedHead = bookedHead.next;
		}else {
			previous.next = temp.next;
		}
		
		Node promoteNode = null;
		
		if(waitingHead != null)
		{
			promoteNode = waitingHead;
			waitingHead = waitingHead.next;
		
		
		if(waitingHead == null)
		{
			waitingTail = null;
		}
		
		promoteNode.data.status = "Booked...";
		promoteNode.next = bookedHead;
		bookedHead = promoteNode;
		
		System.out.println(" Auto-Promote : "+promoteNode.data.name+" moved from waiting List to Booked !\n");
		
		}
		else {
			MAX_Seats++;
		}
	}

}
