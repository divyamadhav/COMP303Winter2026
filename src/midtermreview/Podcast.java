package midtermreview;

public class Podcast implements MusicType
{
	private String podcastName;
	
	public boolean checkPodcastName(String givenString) {
		return givenString.matches("[a-zA-Z ]+");
	}
	
	
	/*
	 * Creates an object of the Podcast type
	 * 
	 * @param podcastName		given name by the podcast creator
	 * @pre podcastName != null podcastName contains only letters and spaces
	 */
	Podcast(String podcastName){
		assert podcastName!=null: "Podcastname should not be Null";
		assert checkPodcastName(podcastName): "Podcastname should contain only letters and spaces";
		
		this.podcastName = podcastName;
	}
	
	public void play() {
		
	}
}
