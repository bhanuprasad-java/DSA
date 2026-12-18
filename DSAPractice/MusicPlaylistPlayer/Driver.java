package MusicPlaylistPlayer;

public class Driver {

	public static void main(String[] args) {
		
		MusicPlayer mp = new MusicPlayer();
		
		mp.addSong("Chuttamalle");
		mp.addSong("Without You");
		mp.addSong("Neelaveni");
		mp.addSong("Daekness");
		
		System.out.println("\nPalyCurrent Song: ");
		mp.palyCurrent();
		
		System.out.println("\nplayprevious song : ");
		mp.previousSong();
		
		System.out.println("\nplay Next Song : ");
		mp.nextSong();
		
		System.out.println("\nremove Current Song : ");
		mp.removeCurrentSong();
		
		
	}
	
	
}
