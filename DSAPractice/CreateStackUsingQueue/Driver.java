package CreateStackUsingQueue;

public class Driver {

	public static void main(String[] args) {
		
		Queue q = new Queue();
		
		q.push(20);
		q.push(30);
		q.push(40);
		q.push(50);
		q.push(60);
		
		System.out.println(q.pop());
		
		System.out.println(q.top());
	}
}
