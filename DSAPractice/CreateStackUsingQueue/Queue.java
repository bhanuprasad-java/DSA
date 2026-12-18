package CreateStackUsingQueue;

public class Queue {

	Node head;
	
	public void push(int data) {
		
		Node nn = new Node(data);
		
		if(head == null)
		{
			head = nn;
			return;
		}
		
		Node temp = head;
		
		while(temp.next != null) {
			temp = temp.next;
		}
		
		temp.next = nn;
	}
	
	public int pop() {
		
		if(head == null) {
			return -1;
		}
		int temp = head.data;
		head = head.next;
		return temp;
	}
	
	public int top() {
		if(head == null) {
			return -1;
		}
		return head.data;
	}
	
	public boolean empty() {
		if(head == null) {
			return true;
		}
		return false;
	}
}
