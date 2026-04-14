package dailymixes;

/**
 * Represents a Song with a name, genre composition,
 * and a suggested playlist.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class Song {

    private String name;
    private GenreSet genreSet;
    private String suggestedPlaylist;

    /**
     * Creates a new Song.
     * 
     * @param name
     *            the song name
     * @param pop
     *            pop percentage
     * @param rock
     *            rock percentage
     * @param country
     *            country percentage
     * @param suggested
     *            suggested playlist
     */
    public Song(String name, int pop, int rock, int country, String suggested) {

        this.name = name;
        this.genreSet = new GenreSet(pop, rock, country);
        this.suggestedPlaylist = suggested;
    }


    /**
     * Gets the song name.
     * 
     * @return song name
     */
    public String getName() {
        return name;
    }


    /**
     * Gets the genre set.
     * 
     * @return genre set
     */
    public GenreSet getGenreSet() {
        return genreSet;
    }


    /**
     * Gets the suggested playlist name.
     * 
     * @return playlist name
     */
    public String getPlaylistName() {
        return suggestedPlaylist;
    }


    /**
     * Returns the string representation of the Song.
     * 
     * @return string representation
     */
    @Override
    public String toString() {

        StringBuilder str = new StringBuilder();

        if (suggestedPlaylist == null || suggestedPlaylist.length() == 0) {
            str.append("No-Playlist ");
        }

        str.append(name);
        str.append(" ");
        str.append(genreSet.toString());

        if (suggestedPlaylist != null && suggestedPlaylist.length() > 0) {
            str.append(" Suggested: ");
            str.append(suggestedPlaylist);
        }

        return str.toString();
    }


    /**
     * Determines if two Song objects are equal.
     * 
     * @param obj
     *            object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Song other = (Song)obj;

        return name.equals(other.name) && genreSet.equals(other.genreSet)
            && suggestedPlaylist.equals(other.suggestedPlaylist);
    }
}
