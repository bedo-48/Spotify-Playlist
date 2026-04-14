package dailymixes;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.Scanner;

/**
 * Parses song and playlist data files for the Daily Mix project.
 * 
 * @author Obed Mavungu
 * @version 2026.04.14
 */
public class PlaylistReader {
    private ArrayQueue<Song> queue;
    private Playlist[] playlists;

    /**
     * Number of expected playlist tokens.
     */
    public static final int PLAYLIST_TOKENS = 8;

    /**
     * Number of expected song tokens when a suggested playlist exists.
     */
    public static final int SONG_TOKENS = 5;

    /**
     * Creates a PlaylistReader and starts the window.
     * 
     * @param songsFileName
     *            name of song input file
     * @param playlistsFileName
     *            name of playlist input file
     * @throws ParseException
     *             if an input line has invalid format
     * @throws DailyMixDataException
     *             if an input line has invalid data values
     * @throws FileNotFoundException
     *             if a file cannot be found
     */
    public PlaylistReader(String songsFileName, String playlistsFileName)
        throws ParseException,
        DailyMixDataException,
        FileNotFoundException {

        queue = readQueueFile(songsFileName);
        playlists = readPlaylistFile(playlistsFileName);

        PlaylistCalculator calculator = new PlaylistCalculator(queue,
            playlists);
        new PlaylistWindow(calculator);
    }


    /**
     * Reads playlist data from a file.
     * 
     * @param playlistFileName
     *            playlist file name
     * @return parsed array of playlists
     * @throws ParseException
     *             if an input line has invalid format
     * @throws DailyMixDataException
     *             if an input line has invalid data values
     * @throws FileNotFoundException
     *             if a file cannot be found
     */
    private Playlist[] readPlaylistFile(String playlistFileName)
        throws ParseException,
        DailyMixDataException,
        FileNotFoundException {

        Playlist[] parsedPlaylists =
            new Playlist[PlaylistCalculator.NUM_PLAYLISTS];

        File newFile = new File(playlistFileName);
        Scanner file = new Scanner(newFile);

        int playlistCounter = 0;
        int lineNumber = 0;

        while (file.hasNextLine()
            && playlistCounter < PlaylistCalculator.NUM_PLAYLISTS) {
            String read = file.nextLine();
            lineNumber++;
            String[] tokens = read.split(",\\s*");

            if (tokens.length != PLAYLIST_TOKENS) {
                file.close();
                throw new ParseException(
                    "Playlist line must contain exactly 8 values.", lineNumber);
            }

            String playlistName = tokens[0];
            int minPop = Integer.valueOf(tokens[1]);
            int minRock = Integer.valueOf(tokens[2]);
            int minCountry = Integer.valueOf(tokens[3]);
            int maxPop = Integer.valueOf(tokens[4]);
            int maxRock = Integer.valueOf(tokens[5]);
            int maxCountry = Integer.valueOf(tokens[6]);
            int maxSongsPerPlaylist = Integer.valueOf(tokens[7]);

            if (!isInValidPercentRange(minPop, minRock, minCountry)
                || !isInValidPercentRange(maxPop, maxRock, maxCountry)) {
                file.close();
                throw new DailyMixDataException(
                    "Playlist genre percentages must be between 0 and 100.");
            }

            Playlist newPlaylist = new Playlist(playlistName, minPop, minRock,
                minCountry, maxPop, maxRock, maxCountry, maxSongsPerPlaylist);

            parsedPlaylists[playlistCounter] = newPlaylist;
            playlistCounter++;
        }

        file.close();

        if (playlistCounter < PlaylistCalculator.NUM_PLAYLISTS) {
            throw new DailyMixDataException(
                "Less than three playlists were provided.");
        }

        return parsedPlaylists;
    }


    /**
     * Reads song data from a file.
     * 
     * @param songFileName
     *            song file name
     * @return parsed queue of songs
     * @throws ParseException
     *             if an input line has invalid format
     * @throws DailyMixDataException
     *             if an input line has invalid data values
     * @throws FileNotFoundException
     *             if a file cannot be found
     */
    private ArrayQueue<Song> readQueueFile(String songFileName)
        throws ParseException,
        DailyMixDataException,
        FileNotFoundException {

        ArrayQueue<Song> parsedSongs = new ArrayQueue<Song>(
            ArrayQueue.DEFAULT_CAPACITY);

        File newFile = new File(songFileName);
        Scanner file = new Scanner(newFile);
        int lineNumber = 0;

        while (file.hasNextLine()) {
            String read = file.nextLine();
            lineNumber++;
            String[] tokens = read.split(",\\s*");

            if (tokens.length < SONG_TOKENS - 1
                || tokens.length > SONG_TOKENS) {
                file.close();
                throw new ParseException(
                    "Song line must contain 4 or 5 values.", lineNumber);
            }

            String songName = tokens[0];
            int pop = Integer.valueOf(tokens[1]);
            int rock = Integer.valueOf(tokens[2]);
            int country = Integer.valueOf(tokens[3]);
            String playlist = "";

            if (tokens.length == SONG_TOKENS) {
                playlist = tokens[4];
                if (playlist.equals("None")) {
                    playlist = "";
                }
            }

            if (!isInValidPercentRange(pop, rock, country)) {
                file.close();
                throw new DailyMixDataException(
                    "Song genre percentages must be between 0 and 100.");
            }

            Song newSong = new Song(songName, pop, rock, country, playlist);
            parsedSongs.enqueue(newSong);
        }

        file.close();
        return parsedSongs;
    }


    /**
     * Checks whether the given percentages are in the valid range.
     * 
     * @param num1
     *            first percentage
     * @param num2
     *            second percentage
     * @param num3
     *            third percentage
     * @return true if all values are between MIN_PERCENT and MAX_PERCENT
     */
    private boolean isInValidPercentRange(int num1, int num2, int num3) {
        return num1 >= PlaylistCalculator.MIN_PERCENT
            && num1 <= PlaylistCalculator.MAX_PERCENT
            && num2 >= PlaylistCalculator.MIN_PERCENT
            && num2 <= PlaylistCalculator.MAX_PERCENT
            && num3 >= PlaylistCalculator.MIN_PERCENT
            && num3 <= PlaylistCalculator.MAX_PERCENT;
    }
}
