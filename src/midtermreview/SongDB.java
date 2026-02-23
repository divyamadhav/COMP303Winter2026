package midtermreview;

import java.util.HashMap;

public class SongDB
{
	private static final HashMap<String, Song> database = new HashMap<>();
	
	private SongDB() {
		
	}
	
	public static Song getSong(String songName) {
		
		if(database.containsKey(songName)) {
			return database.get(songName);
		}
		Song s = new Song(songName);
		database.put(songName, s);
		return s;
	}
	
	public static int getSize() {
		return database.size();
	}
}
