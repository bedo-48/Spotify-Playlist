package dailymixes;

import list.AList;
import student.TestCase;

/**
 * Tests for the PlaylistCalculator class.
 *
 * @author Obed Mavungu
 * @version 2026.04.14
 */
public class PlaylistCalculatorTest extends TestCase {

    private PlaylistCalculator calculator;
    private ArrayQueue<Song> queue;
    private Playlist[] playlists;
    private Song song1;
    private Song song2;
    private Song song3;

    /**
     * Sets up test objects.
     */
    public void setUp() {

        queue = new ArrayQueue<Song>(10);

        song1 = new Song("Hello", 20, 40, 30, "Mix1");
        song2 = new Song("World", 10, 30, 50, "");
        song3 = new Song("BadSong", 95, 95, 95, "Mix2");

        queue.enqueue(song1);
        queue.enqueue(song2);
        queue.enqueue(song3);

        playlists = new Playlist[PlaylistCalculator.NUM_PLAYLISTS];

        playlists[0] = new Playlist("Mix1", 0, 0, 0, 100, 100, 100, 5);
        playlists[1] = new Playlist("Mix2", 20, 20, 0, 80, 80, 80, 5);
        playlists[2] = new Playlist("Mix3", 0, 30, 10, 90, 100, 100, 5);

        calculator = new PlaylistCalculator(queue, playlists);
    }


    /**
     * Tests constructor with null queue.
     */
    public void testConstructorNullQueue() {

        Exception exception = null;

        try {
            new PlaylistCalculator(null, playlists);
        }
        catch (IllegalArgumentException e) {
            exception = e;
        }

        assertNotNull(exception);
    }


    /**
     * Tests getQueue.
     */
    public void testGetQueue() {
        assertEquals(queue, calculator.getQueue());
    }


    /**
     * Tests getPlaylists.
     */
    public void testGetPlaylists() {
        assertEquals(playlists, calculator.getPlaylists());
        assertEquals(3, calculator.getPlaylists().length);
    }


    /**
     * Tests getRejectedTracks.
     */
    public void testGetRejectedTracks() {

        AList<Song> rejected = calculator.getRejectedTracks();

        assertNotNull(rejected);
        assertEquals(0, rejected.getLength());
    }


    /**
     * Tests getPlaylistIndex.
     */
    public void testGetPlaylistIndex() {

        assertEquals(0, calculator.getPlaylistIndex("Mix1"));
        assertEquals(1, calculator.getPlaylistIndex("Mix2"));
        assertEquals(2, calculator.getPlaylistIndex("Mix3"));
        assertEquals(-1, calculator.getPlaylistIndex("Unknown"));
        assertEquals(-1, calculator.getPlaylistIndex(null));
    }


    /**
     * Tests getPlaylistForSong when the song is null.
     */
    public void testGetPlaylistForSongNull() {
        assertNull(calculator.getPlaylistForSong(null));
    }


    /**
     * Tests getPlaylistForSong using the suggested playlist.
     */
    public void testGetPlaylistForSongSuggested() {

        Playlist result = calculator.getPlaylistForSong(song1);

        assertEquals("Mix1", result.getName());
    }


    /**
     * Tests getPlaylistForSong when no suggestion exists.
     */
    public void testGetPlaylistForSongNoSuggestion() {

        Playlist result = calculator.getPlaylistForSong(song2);

        assertNotNull(result);
    }


    /**
     * Tests getPlaylistForSong when suggestion cannot accept song.
     */
    public void testGetPlaylistForSongRejectedSuggested() {
        assertNull(calculator.getPlaylistForSong(song3));
    }


    /**
     * Tests addSongToPlaylist when successful.
     */
    public void testAddSongToPlaylistTrue() {

        assertTrue(calculator.addSongToPlaylist());
        assertEquals(2, calculator.getQueue().getSize());
        assertEquals(1, playlists[0].getNumberOfSongs());
    }


    /**
     * Tests addSongToPlaylist when no playlist can accept.
     */
    public void testAddSongToPlaylistFalse() {

        calculator.addSongToPlaylist();
        calculator.addSongToPlaylist();

        assertFalse(calculator.addSongToPlaylist());
        assertEquals(1, calculator.getQueue().getSize());
    }


    /**
     * Tests addSongToPlaylist when queue is empty.
     */
    public void testAddSongToPlaylistEmptyQueue() {

        ArrayQueue<Song> testQueue = new ArrayQueue<Song>(5);

        PlaylistCalculator emptyCalc = new PlaylistCalculator(testQueue,
            playlists);

        assertFalse(emptyCalc.addSongToPlaylist());
    }


    /**
     * Tests reject when queue has songs.
     */
    public void testReject() {

        int sizeBefore = calculator.getQueue().getSize();

        calculator.reject();

        assertEquals(sizeBefore - 1, calculator.getQueue().getSize());
        assertEquals(1, calculator.getRejectedTracks().getLength());
    }


    /**
     * Tests reject when queue is empty.
     */
    public void testRejectEmptyQueue() {

        ArrayQueue<Song> testQueue = new ArrayQueue<Song>(5);

        PlaylistCalculator emptyCalc = new PlaylistCalculator(testQueue,
            playlists);

        emptyCalc.reject();

        assertEquals(0, emptyCalc.getRejectedTracks().getLength());
        assertTrue(emptyCalc.getQueue().isEmpty());
    }


    /**
     * Tests getPlaylistForSong with invalid suggestion.
     */
    public void testGetPlaylistForSongInvalidSuggestion() {

        Song invalidSong = new Song("UnknownSong", 10, 30, 20, "NotAPlaylist");

        Playlist result = calculator.getPlaylistForSong(invalidSong);

        assertNotNull(result);
    }


    /**
     * Tests when playlist array contains null.
     */
    public void testGetPlaylistForSongWithNullPlaylist() {

        Playlist[] testPlaylists = new Playlist[2];
        testPlaylists[0] = null;
        testPlaylists[1] = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> testQueue = new ArrayQueue<Song>(10);

        PlaylistCalculator calc = new PlaylistCalculator(testQueue,
            testPlaylists);

        Song song = new Song("Song1", 20, 30, 40, "Pop");

        assertNotNull(calc.getPlaylistForSong(song));
    }


    /**
     * Tests playlist selection when a later playlist
     * has greater capacity.
     */
    public void testGetPlaylistForSongGreaterCapacity() {

        Playlist[] testPlaylists = new Playlist[2];

        testPlaylists[0] = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);

        testPlaylists[1] = new Playlist("B", 0, 0, 0, 100, 100, 100, 10);

        ArrayQueue<Song> testQueue = new ArrayQueue<Song>(10);

        PlaylistCalculator calc = new PlaylistCalculator(testQueue,
            testPlaylists);

        Song song = new Song("Song1", 20, 30, 40, "");

        assertEquals(testPlaylists[1], calc.getPlaylistForSong(song));
    }

}
