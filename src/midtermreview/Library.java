package midtermreview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * A music library containing multiple songs, that can
 * be organized in different ways.
 */
public class Library
{
	@SuppressWarnings("unused")
	private List<Song> 	aSongs = new ArrayList<Song>();
	
	private static final Library instance = new Library();
	
	
	private Library() {
		
	}
	
	
	public static Library getinstance() {
		return instance;
	}
	
	public void addSong(String songName) {
		aSongs.add(SongDB.getSong(songName));
	}
	
	public void displayList() {
		for(Song s: aSongs) {
			System.out.println(s.getSongName());
		}
	}
	
}
