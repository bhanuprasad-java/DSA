package Stack;

public class StackDriver {

	public static void main(String[] args) {
		
		Stack s = new Stack();
		
		s.push(101);
		s.push(102);
		s.push(103);
		s.push(104);
		
		s.peek();
		
		s.pop();
		
		s.display();
		

		System.out.println("Is stack empty? " + s.isEmpty());
		
		s.size();
	}
}
