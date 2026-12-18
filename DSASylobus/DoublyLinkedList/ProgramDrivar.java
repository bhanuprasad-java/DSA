package DoublyLinkedList;

public class ProgramDrivar {

	public static void main(String[] args) {
		
		DoublyLinkedList dl = new DoublyLinkedList();
		
		dl.add(101);
		dl.add(102);
		dl.add(103);
		dl.add(104);
		
		dl.displayForword();
		dl.displayBackWord();
		
		dl.addBackend(107);
		
		dl.displayForword();
	}
}
