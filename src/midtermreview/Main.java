package midtermreview;

public class Main
{
	
	public static void main(String[] args)
	{
		Library.getinstance().addSong("thriller");
		Library.getinstance().addSong("baby");
		
		Library.getinstance().displayList();
		
		Song s1 = SongDB.getSong("thriller");
		Song s2 = SongDB.getSong("thriller");
		
		
		
	}
	
}

