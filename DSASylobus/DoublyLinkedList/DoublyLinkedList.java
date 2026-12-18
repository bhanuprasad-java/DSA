package DoublyLinkedList;

public class DoublyLinkedList {

	Node head;
	Node tail;
	
	public DoublyLinkedList() {
		this.head = null;
		this.tail = null;
	}

	public void add(int data) {
		
		Node nn = new Node(data);
		
		if(head == null)
		{
			head = nn;
			tail = nn;
			return;
		}
		
		tail.next = nn;
		nn.prev = tail;
		tail = nn;
	}

	public void displayBackWord() {
		Node temp = tail;
		
		System.out.println("Backward: ");
		
		while(temp != null)
		{
			System.out.print(temp.data+"->");
			temp = temp.prev;
		}
		System.out.println("null");
		return;
	}

	public void displayForword() {
		Node temp = head;
		
		System.out.println("Forword: ");
		
		while(temp != null)
		{
			System.out.print(temp.data+"->");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public void addBackend(int data) {
		
		Node nn = new Node(data);
		
		if(head == null)
		{
			head = nn;
			tail = nn;
			return;
		}
		
		tail.next = nn;
		nn.prev = tail;
		tail = nn;
	}
	
	
	
}
