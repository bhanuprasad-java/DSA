package Stack;

public class Stack {

	private Node top;
	private int size;

	public Stack() {
		this.top = null;
		this.size = 0;
	}

	public void push(int data) {

		Node nn = new Node(data);

		nn.next = top;
		
		top = nn;
		
		size++;
	}

	public void peek() {

		if(isEmpty())
		{
			System.out.println("The Queue Is Empty...");
			return;
		}
		System.out.println(top.data);
	}

	public void pop() {

		if(isEmpty())
		{
			System.out.println("The Stack is Empty...");
			return;
		}
		top = top.next;
		size--;
	}

	public void display() {

		if(isEmpty())
		{
			System.out.println("The Stack is Empty...");
			return;
		}
		
		Node temp = top;
		
		while(temp != null)
		{
			System.out.print(temp.data+" -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public boolean isEmpty() {
		
		return top == null;
	}

	public void size() {
		System.out.println("The Size Of The Stack : "+size);
	}



}
