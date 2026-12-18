package Queue;

public class QueueDriver {

	public static void main(String[] args) {
		
		Queue q = new Queue();
		
		q.offer("Ramu");
		q.offer("Somu");
		q.offer("Kamu");
		q.offer("Lamu");
		
		q.peek();
		
		q.display();
		 
		if(!q.isEmpty())
		{
			q.pool();
		}
		q.display();
	}
}
