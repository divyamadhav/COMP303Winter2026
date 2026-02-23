package midtermreview;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestingClass
{
	@Test
	public void testFlyweight() {
		Song s1 = SongDB.getSong("thriller");
		int size1 = SongDB.getSize();
		
		Song s2 = SongDB.getSong("thriller");
		int size2 = SongDB.getSize();
		
		System.out.println(size1 + " " + size2);
		assertEquals(size1, size2);
		
		assertEquals(s1, s2);
		
		assertEquals(1, SongDB.getSize());
		
	}
}
