package dailymixes;

import list.AList;
import java.util.Arrays;

/**
 * Handles playlist selection and song placement logic.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class PlaylistCalculator {

    /**
     * Number of playlists supported in the system.
     */
    public static final int NUM_PLAYLISTS = 3;

    /**
     * Minimum valid genre percentage.
     */
    public static final int MIN_PERCENT = 0;

    /**
     * Maximum valid genre percentage.
     */
    public static final int MAX_PERCENT = 100;
    private ArrayQueue<Song> songQueue;
    private Playlist[] playlists;
    private AList<Song> rejectedTracks;

    /**
     * Creates a PlaylistCalculator.
     * 
     * @param queue
     *            queue of songs
     * @param playlistsIn
     *            array of playlists
     */
    public PlaylistCalculator(ArrayQueue<Song> queue, Playlist[] playlistsIn) {
        if (queue == null) {
            throw new IllegalArgumentException("Queue cannot be null.");
        }

        songQueue = queue;
        playlists = playlistsIn;
        rejectedTracks = new AList<Song>();
    }


    /**
     * Gets the song queue.
     * 
     * @return queue of songs
     */
    public ArrayQueue<Song> getQueue() {
        return songQueue;
    }


    /**
     * Gets the playlists.
     * 
     * @return array of playlists
     */
    public Playlist[] getPlaylists() {
        return playlists;
    }


    /**
     * Gets the rejected tracks list.
     * 
     * @return rejected songs
     */
    public AList<Song> getRejectedTracks() {
        return rejectedTracks;
    }


    /**
     * Gets the index of a playlist by name.
     * 
     * @param playlist
     *            playlist name
     * @return playlist index or -1 if not found
     */
    public int getPlaylistIndex(String playlist) {
        if (playlist == null) {
            return -1;
        }

        for (int i = 0; i < playlists.length; i++) {
            if (playlists[i] != null && playlists[i].getName().equals(
                playlist)) {
                return i;
            }
        }
        return -1;
    }


    /**
     * Determines the playlist for the given song.
     * 
     * @param nextSong
     *            song to evaluate
     * @return playlist the song can go to, or null if none
     */
    public Playlist getPlaylistForSong(Song nextSong) {
        if (nextSong == null) {
            return null;
        }

        String suggested = nextSong.getPlaylistName();
        int index = getPlaylistIndex(suggested);

        if (suggested != null && suggested.length() > 0 && index != -1) {
            Playlist target = playlists[index];
            if (canAccept(target, nextSong)) {
                return target;
            }
            return null;
        }

        return getPlaylistWithMaximumCapacity(nextSong);
    }


    /**
     * Attempts to add the next song in queue to a playlist.
     * 
     * @return true if the song was added, false otherwise
     */
    public boolean addSongToPlaylist() {
        if (songQueue.isEmpty()) {
            return false;
        }

        Song nextSong = songQueue.getFront();
        Playlist playlist = getPlaylistForSong(nextSong);

        if (playlist != null) {
            playlist.addSong(nextSong);
            songQueue.dequeue();
            return true;
        }

        return false;
    }


    /**
     * Rejects the next song in queue.
     */
    public void reject() {
        if (!songQueue.isEmpty()) {
            rejectedTracks.add(songQueue.dequeue());
        }
    }


    /**
     * Determines if a playlist can accept a given song.
     */
    private boolean canAccept(Playlist playlist, Song song) {

        if (playlist == null || song == null) {
            return false;
        }

        if (playlist.isFull()) {
            return false;
        }

        return song.getGenreSet().isWithinRange(playlist.getMinGenreSet(),
            playlist.getMaxGenreSet());
    }


    private Playlist getPlaylistWithMaximumCapacity(Song aSong) {

        if (aSong == null) {
            return null;
        }

        Playlist best = null;

        for (int i = 0; i < playlists.length; i++) {

            Playlist current = playlists[i];

            if (current != null && canAccept(current, aSong)) {

                if (best == null || current.getCapacity() > best
                    .getCapacity()) {
                    best = current;
                }
            }
        }

        return best;
    }

}
