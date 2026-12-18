package TextEditor;

public class Driver {

	public static void main(String[] args) {
		
		LinkedList ll = new LinkedList();
		
		ll.typeText("Hello");
		ll.typeText("Hello World");
		ll.typeText("Hello World!");
		
//		System.out.println(ll.current.text);
//		System.out.println(ll.current.next.text);
//		System.out.println(ll.current.next.next.text);
//		System.out.println(ll.current.next.next.next.text);
		
		System.out.println(ll.undo());
		System.out.println(ll.undo());
		
		System.out.println(ll.redo());
		
		ll.typeText("Hello Java");
		System.out.println(ll.redo());
	}
}
