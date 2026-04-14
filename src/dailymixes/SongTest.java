package dailymixes;

import student.TestCase;

/**
 * Tests for Song.
 * 
 * @author Obed Mavungu
 * @version 2026.04.14
 */
public class SongTest extends TestCase {

    private Song song1;
    private Song song2;
    private Song song3;

    /**
     * Sets up test objects.
     */
    public void setUp() {
        song1 = new Song("Hello", 20, 40, 30, "Mix1");
        song2 = new Song("World", 10, 30, 50, "");
        song3 = new Song("Hello", 20, 40, 30, "Mix1");
    }


    /**
     * Tests getName.
     */
    public void testGetName() {
        assertEquals("Hello", song1.getName());
    }


    /**
     * Tests getPlaylistName.
     */
    public void testGetPlaylistName() {
        assertEquals("Mix1", song1.getPlaylistName());
    }


    /**
     * Tests getGenreSet.
     */
    public void testGetGenreSet() {
        GenreSet gs = song1.getGenreSet();
        assertEquals(20, gs.getPop());
        assertEquals(40, gs.getRock());
        assertEquals(30, gs.getCountry());
    }


    /**
     * Tests toString with suggested playlist.
     */
    public void testToStringSuggested() {
        assertEquals("Hello Pop:20 Rock:40 Country:30 Suggested: Mix1", song1
            .toString());
    }


    /**
     * Tests toString with empty playlist.
     */
    public void testToStringNoPlaylist() {
        assertEquals("No-Playlist World Pop:10 Rock:30 Country:50", song2
            .toString());
    }


    /**
     * Tests toString with null playlist.
     */
    public void testToStringNullPlaylist() {
        Song song = new Song("TestSong", 10, 20, 30, null);
        assertEquals("No-Playlist TestSong Pop:10 Rock:20 Country:30", song
            .toString());
    }


    /**
     * Tests equals when objects are equal.
     */
    public void testEqualsTrue() {
        assertTrue(song1.equals(song3));
    }


    /**
     * Tests equals when objects differ.
     */
    public void testEqualsFalse() {
        assertFalse(song1.equals(song2));
    }


    /**
     * Tests equals with self.
     */
    public void testEqualsSelf() {
        assertTrue(song1.equals(song1));
    }


    /**
     * Tests equals with null.
     */
    public void testEqualsNull() {
        assertFalse(song1.equals(null));
    }


    /**
     * Tests equals with different type.
     */
    public void testEqualsDifferentType() {
        assertFalse(song1.equals("hello"));
    }


    /**
     * Tests equals when suggested playlist is different.
     */
    public void testEqualsDifferentSuggestedPlaylist() {

        Song s1 = new Song("Song1", 20, 30, 40, "Pop");
        Song s2 = new Song("Song1", 20, 30, 40, "Rock");

        assertFalse(s1.equals(s2));
    }


    /**
     * Tests equals when names are different.
     */
    public void testEqualsDifferentName() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");
        Song s2 = new Song("Song2", 20, 30, 40, "Pop");

        assertFalse(s1.equals(s2));
    }


    /**
     * Tests equals when genre sets are different.
     */
    public void testEqualsDifferentGenreSet() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");
        Song s2 = new Song("Song1", 99, 30, 40, "Pop");

        assertFalse(s1.equals(s2));
    }


    /**
     * Tests equals when suggested playlists are different.
     */
    public void testEqualsDifferentSuggestedPlaylist1() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");
        Song s2 = new Song("Song1", 20, 30, 40, "Rock");

        assertFalse(s1.equals(s2));
    }


    /**
     * Tests equals when songs are equal.
     */
    public void testEqualsEqual() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");
        Song s2 = new Song("Song1", 20, 30, 40, "Pop");

        assertTrue(s1.equals(s2));
    }


    /**
     * Tests equals with self.
     */
    public void testEqualsSelf1() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");

        assertTrue(s1.equals(s1));
    }


    /**
     * Tests equals with null.
     */
    public void testEqualsNull1() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");

        assertFalse(s1.equals(null));
    }


    /**
     * Tests equals with different type.
     */
    public void testEqualsDifferentType1() {
        Song s1 = new Song("Song1", 20, 30, 40, "Pop");

        assertFalse(s1.equals("hello"));
    }

}
