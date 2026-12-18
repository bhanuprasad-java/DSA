package MusicPlaylistPlayer;

public class MusicPlayer {

	Node head;
	
	public void addSong(String songName) {
		
		Node nn = new Node(songName);
		
		if(head == null)
		{
			head = nn;
			return;
		}
		
		Node temp = head;
				
		while(temp.next != null)
		{
			temp = temp.next;
		}
		
		temp.next = nn;
		nn.prev = temp;
	}

	public void palyCurrent() {
		
		if(head == null)
		{
			System.out.println("The Play List Is Empty...");
			return;
		}
		
		System.out.println(head.data);
		return;
		
	}

	public void nextSong() {
		
		if(head == null)
		{
			System.out.println("The Play List is Empty....");
			return;
		}
		if(head.next == null)
		{
			System.out.println("There is No next Song...");
			return;
		}
		head = head.next;
		System.out.println(head.data);
	}

	public void previousSong() {
		
		if(head == null)
		{
			System.out.println("The Playlist is Empty...");
			return;
		}else if(head.prev == null)
		{
			System.out.println("This is The First Song...");
			return;
		}
		
		head = head.prev;
		System.out.println(head.data);
	}

	public void removeCurrentSong() {
		
		if(head == null)
		{
			System.out.println("The Playlist is Empty....");
			return;
		}else if(head.next == null && head.prev == null)
		{
			head = null;
			System.out.println("Removed the Only song. Playlist is Empty...");
			return;
		}else if(head.next == null)
		{
			head = head.prev;
			head.next = null;
			return;
		}else if(head.prev == null)
		{
			head = head.next;
			head.prev = null;
			return;
		}else {
			head.prev.next = head.next;
			head.next.prev = head.prev;
			head = head.next;
			System.out.println("Now Playing : "+head.data);
		}
	}
	
	

}
