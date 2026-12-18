package LinkedList;

public class SingleLinkedListDriver {

	public static void main(String[] args) {
		
		SingleLinkedList sl = new SingleLinkedList();
		
		sl.add(10);
		sl.add(20);
		sl.add(30);
		sl.add(40);
		
		sl.display();
		
		sl.removeLast();
		sl.display();
		
		sl.insertAtBegining(5);
		sl.display();
		
		sl.removeAtBegining();
		sl.display();
		
		sl.addAtIndex(70,3);
		sl.display();
	}
}
