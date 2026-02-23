package midtermreview;

import java.util.Optional;

/**
 * Represents an audio file and its meta-data.
 */
public class Song implements MusicType
{
	private String songName;
	private String artistName;
	private Optional<Genre> aGenre;
	
	Song(String songName, String artistName, Genre g){
		this.songName = songName;
		this.artistName = artistName;
		this.aGenre = Optional.ofNullable(g);
		
	}
	
	Song(String songName, String artistName){
		this.songName = songName;
		this.artistName = artistName;
		this.aGenre = Optional.empty();
	}
	
	Song(String songName){
		this.songName = songName;
		this.aGenre = Optional.empty();
	}
	
	public void play() {
		
	}

	public String getSongName()
	{
		return songName;
	}

	public void setSongName(String songName)
	{
		this.songName = songName;
	}

	public String getArtistName()
	{
		return artistName;
	}

	public void setArtistName(String artistName)
	{
		this.artistName = artistName;
	}

	public Optional<Genre> getaGenre()
	{
		return aGenre;
	}

	public void setaGenre(Optional<Genre> aGenre)
	{
		this.aGenre = aGenre;
	}
	
	
	
}
