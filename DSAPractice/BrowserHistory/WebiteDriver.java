package BrowserHistory;

public class WebiteDriver {

	public static void main(String[] args) {
		
		BrowserHistory s = new BrowserHistory();
		
		s.search("insta.com");
		s.search("FaceBook.com");
		s.search("Youtube.com");
		s.search("watsApp.com");
		
		s.refresh();
		System.out.println();
		
		s.previousweb();
		s.refresh();
		System.out.println();
		
		s.previousweb();
		s.refresh();
		System.out.println();
		
		s.previousweb();
		s.refresh();
		System.out.println();
		
		s.previousweb();
		s.refresh();
		System.out.println();
		
		s.nextweb();
		s.refresh();
		System.out.println();
		
		s.nextweb();
		s.refresh();
		System.out.println();
		
		s.previousweb();
		s.refresh();
		System.out.println();
		
	}
}
