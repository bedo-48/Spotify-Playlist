package dailymixes;

import student.TestCase;

/**
 * Tests for Song.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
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
     * Tests equals with same object.
     */
    public void testEqualsSelf() {
        assertTrue(song1.equals(song1));
    }
}
