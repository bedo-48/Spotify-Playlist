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
     * Tests getPlaylistForSong with null.
     */
    public void testGetPlaylistForSongNull() {
        assertNull(calculator.getPlaylistForSong(null));
    }


    /**
     * Tests getPlaylistForSong with valid suggested playlist.
     */
    public void testGetPlaylistForSongSuggested() {
        Playlist result = calculator.getPlaylistForSong(song1);
        assertEquals("Mix1", result.getName());
    }


    /**
     * Tests getPlaylistForSong with no suggested playlist.
     */
    public void testGetPlaylistForSongNoSuggestion() {
        Playlist result = calculator.getPlaylistForSong(song2);
        assertNotNull(result);
    }


    /**
     * Tests getPlaylistForSong when suggested playlist cannot accept song.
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
     * Tests addSongToPlaylist when no acceptable playlist exists.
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
        ArrayQueue<Song> emptyQueue = new ArrayQueue<Song>(5);
        PlaylistCalculator emptyCalc = new PlaylistCalculator(emptyQueue,
            playlists);

        assertFalse(emptyCalc.addSongToPlaylist());
    }


    /**
     * Tests reject.
     */
    public void testReject() {
        int queueSizeBefore = calculator.getQueue().getSize();

        calculator.reject();

        assertEquals(queueSizeBefore - 1, calculator.getQueue().getSize());
        assertEquals(1, calculator.getRejectedTracks().getLength());
    }


    /**
     * Tests reject when queue is empty.
     */
    public void testRejectEmptyQueue() {
        ArrayQueue<Song> emptyQueue = new ArrayQueue<Song>(5);
        PlaylistCalculator emptyCalc = new PlaylistCalculator(emptyQueue,
            playlists);

        emptyCalc.reject();

        assertEquals(0, emptyCalc.getRejectedTracks().getLength());
        assertTrue(emptyCalc.getQueue().isEmpty());
    }


    /**
     * Tests getPlaylistIndex when a playlist slot is null.
     */
    public void testGetPlaylistIndexWithNullSlot() {
        Playlist[] customPlaylists = new Playlist[3];
        customPlaylists[0] = new Playlist("Mix1", 0, 0, 0, 100, 100, 100, 5);
        customPlaylists[1] = null;
        customPlaylists[2] = new Playlist("Mix3", 0, 0, 0, 100, 100, 100, 5);

        PlaylistCalculator calc = new PlaylistCalculator(new ArrayQueue<Song>(
            5), customPlaylists);

        assertEquals(0, calc.getPlaylistIndex("Mix1"));
        assertEquals(2, calc.getPlaylistIndex("Mix3"));
        assertEquals(-1, calc.getPlaylistIndex("Mix2"));
    }


    /**
     * Tests getPlaylistForSong with invalid suggested playlist name.
     */
    public void testGetPlaylistForSongInvalidSuggestion() {
        Song invalidSuggested = new Song("UnknownSong", 10, 30, 20,
            "NotAPlaylist");

        Playlist result = calculator.getPlaylistForSong(invalidSuggested);

        assertNotNull(result);
    }


    /**
     * Tests getPlaylistForSong with empty suggested playlist.
     */
    public void testGetPlaylistForSongEmptySuggestion() {
        Song noSuggestion = new Song("NoSuggestion", 15, 35, 20, "");

        Playlist result = calculator.getPlaylistForSong(noSuggestion);

        assertNotNull(result);
    }


    /**
     * Tests getPlaylistForSong with null suggested playlist.
     */
    public void testGetPlaylistForSongNullSuggestion() {
        Song nullSuggestion = new Song("NullSuggestion", 15, 35, 20, null);

        Playlist result = calculator.getPlaylistForSong(nullSuggestion);

        assertNotNull(result);
    }


    /**
     * Tests reject when queue is not empty.
     */
    public void testRejectNonEmptyQueue() {
        int queueSizeBefore = calculator.getQueue().getSize();

        calculator.reject();

        assertEquals(queueSizeBefore - 1, calculator.getQueue().getSize());
        assertEquals(1, calculator.getRejectedTracks().getLength());
    }


    /**
     * Tests addSongToPlaylist when a full playlist is suggested.
     */
    public void testAddSongToPlaylistFullSuggestedPlaylist() {
        ArrayQueue<Song> customQueue = new ArrayQueue<Song>(5);
        Playlist[] customPlaylists = new Playlist[3];

        Playlist fullMix = new Playlist("Mix1", 0, 0, 0, 100, 100, 100, 1);
        fullMix.addSong(new Song("Existing", 10, 10, 10, "Mix1"));

        customPlaylists[0] = fullMix;
        customPlaylists[1] = new Playlist("Mix2", 0, 0, 0, 100, 100, 100, 5);
        customPlaylists[2] = new Playlist("Mix3", 0, 0, 0, 100, 100, 100, 5);

        Song suggestedFull = new Song("NextSong", 20, 20, 20, "Mix1");
        customQueue.enqueue(suggestedFull);

        PlaylistCalculator calc = new PlaylistCalculator(customQueue,
            customPlaylists);

        assertFalse(calc.addSongToPlaylist());
        assertEquals(1, calc.getQueue().getSize());
    }


    /**
     * Tests getPlaylistForSong when no playlist can accept the song.
     */
    public void testGetPlaylistForSongNoAcceptablePlaylist() {
        Song impossibleSong = new Song("Impossible", 100, 100, 100, "");

        Playlist[] strictPlaylists = new Playlist[3];
        strictPlaylists[0] = new Playlist("A", 0, 0, 0, 10, 10, 10, 5);
        strictPlaylists[1] = new Playlist("B", 0, 0, 0, 20, 20, 20, 5);
        strictPlaylists[2] = new Playlist("C", 0, 0, 0, 30, 30, 30, 5);

        PlaylistCalculator calc = new PlaylistCalculator(new ArrayQueue<Song>(
            5), strictPlaylists);

        assertNull(calc.getPlaylistForSong(impossibleSong));
    }


    /**
     * Tests getPlaylistForSong when the song is null.
     */
    public void testGetPlaylistForSongNullSong() {
        assertNull(calculator.getPlaylistForSong(null));
    }


    /**
     * Tests getPlaylistForSong when the playlists array contains a null entry.
     */
    public void testGetPlaylistForSongWithNullPlaylistInArray() {
        Playlist[] testPlaylists = new Playlist[3];
        testPlaylists[0] = null;
        testPlaylists[1] = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);
        testPlaylists[2] = new Playlist("C", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        Song testSong = new Song("Song1", 20, 30, 40, "");

        assertNotNull(calc.getPlaylistForSong(testSong));
    }


    /**
     * Tests getPlaylistForSong when the song is acceptable and a playlist is
     * returned.
     */
    public void testGetPlaylistForSongValidSong() {
        Song acceptableSong = new Song("GoodSong", 20, 30, 40, "");
        assertNotNull(calculator.getPlaylistForSong(acceptableSong));
    }


    /**
     * Tests getPlaylistForSong when a null playlist is in the array.
     */
    public void testGetPlaylistForSongWithNullPlaylistInArray1() {
        Playlist[] testPlaylists = new Playlist[3];
        testPlaylists[0] = null;
        testPlaylists[1] = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);
        testPlaylists[2] = new Playlist("C", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        Song testSong = new Song("Song1", 20, 30, 40, "Pop");

        assertNotNull(calc.getPlaylistForSong(testSong));
    }


    /**
     * Tests getPlaylistForSong when the song is null.
     */
    public void testGetPlaylistForSongWithNullSong() {
        Playlist[] testPlaylists = new Playlist[2];
        testPlaylists[0] = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);
        testPlaylists[1] = new Playlist("C", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        assertNull(calc.getPlaylistForSong(null));
    }


    /**
     * Tests getPlaylistForSong when the playlist is full.
     */
    public void testGetPlaylistForSongWithFullPlaylist() {
        Playlist[] testPlaylists = new Playlist[1];
        testPlaylists[0] = new Playlist("B", 0, 0, 0, 100, 100, 100, 1);

        Song firstSong = new Song("Song1", 20, 30, 40, "Pop");
        Song secondSong = new Song("Song2", 25, 35, 45, "Rock");

        testPlaylists[0].addSong(firstSong);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        assertNull(calc.getPlaylistForSong(secondSong));
    }


    /**
     * Tests getPlaylistForSong when the song is within playlist range.
     */
    public void testGetPlaylistForSongWithinRange() {
        Playlist[] testPlaylists = new Playlist[1];
        testPlaylists[0] = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        Song testSong = new Song("Song1", 20, 30, 40, "Pop");

        assertEquals(testPlaylists[0], calc.getPlaylistForSong(testSong));
    }


    /**
     * Tests getPlaylistForSong when the song is out of playlist range.
     */
    public void testGetPlaylistForSongOutOfRange() {
        Playlist[] testPlaylists = new Playlist[1];
        testPlaylists[0] = new Playlist("B", 50, 50, 50, 60, 60, 60, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);
        PlaylistCalculator calc = new PlaylistCalculator(queue, testPlaylists);

        Song testSong = new Song("Song1", 20, 30, 40, "Pop");

        assertNull(calc.getPlaylistForSong(testSong));
    }
    /**
     * Tests getPlaylistForSong when the song is null.
     */
    public void testGetPlaylistForSongWithNullSong1() {

        Playlist[] playlists = new Playlist[2];
        playlists[0] = new Playlist("A", 0, 0, 0, 100, 100, 100, 5);
        playlists[1] = new Playlist("B", 0, 0, 0, 100, 100, 100, 5);

        ArrayQueue<Song> queue = new ArrayQueue<Song>(10);

        PlaylistCalculator calc = new PlaylistCalculator(queue, playlists);

        assertNull(calc.getPlaylistForSong(null));
    }
}
