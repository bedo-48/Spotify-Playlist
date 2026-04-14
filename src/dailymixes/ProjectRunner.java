package dailymixes;

import java.io.FileNotFoundException;
import java.text.ParseException;

/**
 * Starts the Daily Mix program.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class ProjectRunner {

    /**
     * Main entry point of program.
     * 
     * @param args
     *            command line arguments
     * @throws ParseException
     *             if input format is invalid
     * @throws DailyMixDataException
     *             if data values are invalid
     * @throws FileNotFoundException
     *             if a file cannot be found
     */
    public static void main(String[] args)
        throws ParseException,
        DailyMixDataException,
        FileNotFoundException {

        if (args.length == 2) {
            new PlaylistReader(args[0], args[1]);
        }
        else {
            new PlaylistReader("input.txt", "playlists.txt");
        }
    }
}
