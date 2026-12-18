package LinkedList;

public class SingleLinkedList {

	Node head;
	
	public SingleLinkedList()
	{
		this.head = null;
	}
	
	public void add(int data)
	{
//		Java goes to your computer's RAM, creates a brand-new Node object,
//		and puts your data (e.g., 20) into it.
		
		Node newNode = new Node(data);
		
		if(head == null)
		{
			head = newNode;
			return;
		}
		
		Node temp = head;
		
		while(temp.next != null)
		{
			temp = temp.next;
		}
		
		temp.next = newNode;
	}
	
	public void display()
	{
		if(head == null)
		{
			System.out.println("The Linked List Is Empty...");
			return;
		}
		
		Node temp = head;
		
		while(temp != null)
		{
			System.out.print(temp.data+" -> ");
			temp = temp.next;
		}
		System.out.print("null");
		System.out.println();
	}

	public void removeLast() {
		
		if(head == null)
		{
			System.out.println("The List Is Empty...");
			return;
		}
		
		if(head.next == null)
		{
			head = null;
			return;
		}
		
		Node temp = head;
		
		while(temp.next.next != null)
		{
			temp = temp.next;
		}
		
		temp.next = null;
	}

	public void insertAtBegining(int data) {
		
		Node newNode = new Node(data);
		
		newNode.next = head;
		
		head = newNode;
	}

	public void removeAtBegining() {
		
		if(head == null)
		{
			System.out.println("The List Is Empty...");
			return;
		}
		
		head = head.next;
	}

	public void addAtIndex(int data, int index) {
		
		if( index == 0)
		{
			insertAtBegining(data);
			return;
		}
		
		Node newNode = new Node(data);
		
		Node temp = head;
		
		for(int i = 0 ; i <= index - 1 ; i++)
		{
			if(temp == null)
			{
				System.out.println("Index out of bounds! Cannot insert...");
				return;
			}
			
			temp = temp.next;
		}
		
		newNode.next = temp.next;
		
		temp.next = newNode;
	}
	
	
}
