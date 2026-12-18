package CreateQueueUsingStack;

public class Stack {

	Node top;

	public void push(int data) {
		
		Node nn = new Node(data);
		
		if(top == null) {
			top = nn;
			return;
		}
		
		nn.next = top;
		top = nn;
	}

	public int peek() {
		if(top == null) {
			return -1;
		}
		return top.data;
	}

	public int pop() {
		if(top == null) {
			return -1;
		}
		int val = top.data;
		top = top.next;
		return val;
	}

	public boolean empty() {
		return top == null;
	}
	
	
}
