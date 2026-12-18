package TextEditor;

public class LinkedList {

	Node current;
	
	public void typeText(String text) {
		
		Node nn = new Node(text);
		
		if(current == null)
		{
			current = nn;
			return;
		}
		
		current.next = nn;
		nn.prev = current;
		current = nn;
	}

	public String undo() {
		
		if(current == null) {
			return "The Nothing to redo";
		}else if(current.prev == null) {
			return "This is the Only data Present";
		}else {
			current = current.prev;
			return current.text;
		}
	}

	public String redo() {
		if(current == null)
		{
			return "Nothig to redo";
		}else if(current.next == null) {
			return "This is The Only Data";
		}else {
			current = current.next;
			return current.text;
		}
	}
	
	

}
