package dailymixes;

import student.TestCase;

/**
 * Tests for the Playlist class.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class PlaylistTest extends TestCase {

    private Playlist playlist;
    private Playlist samePlaylist;
    private Playlist differentPlaylist;
    private Song validSong;
    private Song invalidSong;

    /**
     * Sets up test objects.
     */
    public void setUp() {
        playlist = new Playlist("Favorites", 10, 20, 30, 50, 60, 70, 3);
        samePlaylist = new Playlist("Favorites", 10, 20, 30, 50, 60, 70, 3);
        differentPlaylist = new Playlist("Mix", 0, 0, 0, 10, 10, 10, 2);

        validSong = new Song("Song1", 20, 30, 40, "Favorites");
        invalidSong = new Song("Song2", 90, 90, 90, "Favorites");
    }


    /**
     * Tests constructor and getters.
     */
    public void testConstructorAndGetters() {
        assertEquals("Favorites", playlist.getName());
        assertEquals(3, playlist.getCapacity());
        assertEquals(new GenreSet(10, 20, 30), playlist.getMinGenreSet());
        assertEquals(new GenreSet(50, 60, 70), playlist.getMaxGenreSet());
    }


    /**
     * Tests compareTo when maxGenreSet decides the result.
     */
    public void testCompareToMaxGenreSet() {
        Playlist p1 = new Playlist("A", 10, 20, 30, 40, 50, 60, 3);
        Playlist p2 = new Playlist("A", 10, 20, 30, 45, 55, 65, 3);

        assertTrue(p1.compareTo(p2) < 0);
        assertTrue(p2.compareTo(p1) > 0);
    }


    /**
     * Tests compareTo when name decides the result.
     */
    public void testCompareToName() {
        Playlist p1 = new Playlist("Alpha", 10, 20, 30, 40, 50, 60, 3);
        Playlist p2 = new Playlist("Beta", 10, 20, 30, 40, 50, 60, 3);

        assertTrue(p1.compareTo(p2) < 0);
        assertTrue(p2.compareTo(p1) > 0);
    }


    /**
     * Tests equals with self.
     */
    public void testEqualsSelf() {
        assertTrue(playlist.equals(playlist));
    }


    /**
     * Tests equals when fields differ.
     */
    public void testEqualsDifferentFields() {
        Playlist differentName = new Playlist("Different", 10, 20, 30, 50, 60,
            70, 3);

        assertFalse(playlist.equals(differentName));
    }


    /**
     * Tests equals when songs inside playlists differ.
     */
    public void testEqualsDifferentSongs() {
        Playlist p1 = new Playlist("Favorites", 10, 20, 30, 50, 60, 70, 3);
        Playlist p2 = new Playlist("Favorites", 10, 20, 30, 50, 60, 70, 3);

        p1.addSong(new Song("Song1", 20, 30, 40, "Favorites"));
        p2.addSong(new Song("Song2", 20, 30, 40, "Favorites"));

        assertFalse(p1.equals(p2));
    }


    /**
     * Tests spaces left.
     */
    public void testGetSpacesLeft() {
        assertEquals(3, playlist.getSpacesLeft());
        playlist.addSong(validSong);
        assertEquals(2, playlist.getSpacesLeft());
    }


    /**
     * Tests isFull.
     */
    public void testIsFull() {
        assertFalse(playlist.isFull());

        playlist.addSong(validSong);
        playlist.addSong(new Song("Song3", 15, 25, 35, ""));
        playlist.addSong(new Song("Song4", 30, 40, 50, ""));

        assertTrue(playlist.isFull());
    }


    /**
     * Tests addSong when valid.
     */
    public void testAddSongValid() {
        assertTrue(playlist.addSong(validSong));
        assertEquals(2, playlist.getSpacesLeft());
    }


    /**
     * Tests addSong when invalid.
     */
    public void testAddSongInvalid() {
        assertFalse(playlist.addSong(invalidSong));
        assertEquals(3, playlist.getSpacesLeft());
    }


    /**
     * Tests addSong when full.
     */
    public void testAddSongFull() {
        playlist.addSong(validSong);
        playlist.addSong(new Song("Song3", 15, 25, 35, ""));
        playlist.addSong(new Song("Song4", 30, 40, 50, ""));

        assertFalse(playlist.addSong(new Song("Song5", 20, 25, 40, "")));
    }


    /**
     * Tests equals when playlists are equal.
     */
    public void testEqualsTrue() {
        assertTrue(playlist.equals(samePlaylist));

        playlist.addSong(validSong);
        samePlaylist.addSong(new Song("Song1", 20, 30, 40, "Favorites"));

        assertTrue(playlist.equals(samePlaylist));
    }


    /**
     * Tests equals when playlists are different.
     */
    public void testEqualsFalse() {
        assertFalse(playlist.equals(differentPlaylist));
        assertFalse(playlist.equals(null));
        assertFalse(playlist.equals("hello"));
    }


    /**
     * Tests compareTo with different capacities.
     */
    public void testCompareToCapacity() {
        Playlist bigger = new Playlist("Bigger", 10, 20, 30, 50, 60, 70, 5);
        assertTrue(playlist.compareTo(bigger) < 0);
        assertTrue(bigger.compareTo(playlist) > 0);
    }


    /**
     * Tests compareTo with spaces left.
     */
    public void testCompareToSpacesLeft() {
        Playlist p1 = new Playlist("P1", 10, 20, 30, 50, 60, 70, 3);
        Playlist p2 = new Playlist("P2", 10, 20, 30, 50, 60, 70, 3);

        p1.addSong(validSong);

        assertTrue(p1.compareTo(p2) < 0);
        assertTrue(p2.compareTo(p1) > 0);
    }


    /**
     * Tests toString.
     */
    public void testToString() {
        assertEquals("Playlist: Favorites, # of songs: 0 (cap: 3), Requires: "
            + "Pop:10%-50%, Rock:20%-60%, Country:30%-70%", playlist
                .toString());
    }


    /**
     * Tests equals with itself.
     */
    public void testEqualsSelf1() {
        assertTrue(playlist.equals(playlist));
    }


    /**
     * Tests equals with an equal object.
     */
    public void testEqualsEqual() {
        assertTrue(playlist.equals(samePlaylist));
    }


    /**
     * Tests equals with a different playlist.
     */
    public void testEqualsDifferentPlaylist() {
        assertFalse(playlist.equals(differentPlaylist));
    }


    /**
     * Tests equals with null.
     */
    public void testEqualsNull() {
        assertFalse(playlist.equals(null));
    }


    /**
     * Tests equals with a different type.
     */
    public void testEqualsDifferentType() {
        assertFalse(playlist.equals("hello"));
    }


    /**
     * Tests equals when names are different.
     */
    public void testEqualsDifferentName() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);

        assertFalse(p1.equals(p2));
    }


    /**
     * Tests equals when capacity is different.
     */
    public void testEqualsDifferentCapacity() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 0, 0, 0, 100, 100, 100, 10);

        assertFalse(p1.equals(p2));
    }


    /**
     * Tests equals when min genre set is different.
     */
    public void testEqualsDifferentMinGenreSet() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 10, 0, 0, 100, 100, 100, 5);

        assertFalse(p1.equals(p2));
    }


    /**
     * Tests equals when max genre set is different.
     */
    public void testEqualsDifferentMaxGenreSet() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 0, 0, 0, 90, 100, 100, 5);

        assertFalse(p1.equals(p2));
    }


    /**
     * Tests equals when playlists are equal.
     */
    public void testEqualsEqualPlaylists() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);

        assertTrue(p1.equals(p2));
    }


    /**
     * Tests compareTo when minGenreSet is different (minCompare != 0).
     */
    public void testCompareToDifferentMinGenre() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 10, 0, 0, 100, 100, 100, 5);

        assertTrue(p1.compareTo(p2) != 0);
    }


    /**
     * Tests compareTo when minGenreSet is equal (minCompare == 0).
     */
    public void testCompareToEqualMinGenre() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);

        assertEquals(0, p1.compareTo(p2));
    }


    /**
     * Tests equals when numberOfSongs is different.
     */
    public void testEqualsDifferentNumberOfSongs() {

        Playlist p1 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        Playlist p2 = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);

        Song s = new Song("Song1", 20, 30, 40, "Pop");

        p1.addSong(s); // p1 has 1 song, p2 has 0

        assertFalse(p1.equals(p2));
    }

}
