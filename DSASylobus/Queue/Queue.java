package Queue;

public class Queue {

	private Node head;
	private Node tail;
	
	public Queue() {
		this.head = null;
		this.tail = null;
	}
	
	public void offer(String data) {
		
		Node nn = new Node(data);
		
		if(head != null)
		{
			tail.next = nn;
			tail = nn;
			return;
		}
		head = nn;
		tail = nn;
	}

	public void peek() {
		
		if(head == null)
		{
			System.out.println("The Queue Is Empty...");
			return;
		}
		System.out.println(head.data);
	}

	public void display() {
		
		Node temp = head;
		
		if(head == null)
		{
			System.out.println("The Queue Is Empty...");
			return;
		}
		
		while(temp != null)
		{
			System.out.print(temp.data+" -> ");
			temp = temp.next;
		}
		System.out.println("null");
		
	}

	public void pool() {
		
		if(head == null)
		{
			System.out.println("Underflw! The Queue Is Empty...");
			return ;
		}
		
		System.out.println(head.data);
		head = head.next;
	}

	public boolean isEmpty() {
		if(head == null)
		{
			return true;
		}
		return false;
	}
	
	

}
