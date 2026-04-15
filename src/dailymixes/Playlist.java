package dailymixes;

/**
 * Represents a playlist with genre requirements and capacity.
 * 
 * @author Obed Mavungu
 * @version 2026.04.14
 */
public class Playlist implements Comparable<Playlist> {

    private String name;
    private GenreSet minGenreSet;
    private GenreSet maxGenreSet;
    private Song[] songs;
    private int numberOfSongs;
    private int capacity;

    /**
     * Creates a Playlist with genre limits and capacity.
     *
     * @param playlistName
     *            name of the playlist
     * @param minPop
     *            minimum pop percentage
     * @param minRock
     *            minimum rock percentage
     * @param minCountry
     *            minimum country percentage
     * @param maxPop
     *            maximum pop percentage
     * @param maxRock
     *            maximum rock percentage
     * @param maxCountry
     *            maximum country percentage
     * @param playlistCap
     *            maximum number of songs allowed in the playlist
     */
    public Playlist(
        String playlistName,
        int minPop,
        int minRock,
        int minCountry,
        int maxPop,
        int maxRock,
        int maxCountry,
        int playlistCap) {

        name = playlistName;
        minGenreSet = new GenreSet(minPop, minRock, minCountry);
        maxGenreSet = new GenreSet(maxPop, maxRock, maxCountry);
        capacity = playlistCap;
        songs = new Song[capacity];
        numberOfSongs = 0;
    }


    /**
     * Gets the name of the playlist.
     *
     * @return name of the playlist
     */
    public String getName() {
        return name;
    }


    /**
     * Gets the playlist capacity.
     *
     * @return maximum number of songs
     */
    public int getCapacity() {
        return capacity;
    }


    /**
     * Gets the minimum genre requirements.
     *
     * @return minimum GenreSet
     */
    public GenreSet getMinGenreSet() {
        return minGenreSet;
    }


    /**
     * Gets the maximum genre requirements.
     *
     * @return maximum GenreSet
     */
    public GenreSet getMaxGenreSet() {
        return maxGenreSet;
    }


    /**
     * Gets remaining spaces in the playlist.
     *
     * @return number of available spaces
     */
    public int getSpacesLeft() {
        return capacity - numberOfSongs;
    }


    /**
     * Checks if the playlist is full.
     *
     * @return true if playlist has reached capacity
     */
    public boolean isFull() {
        return numberOfSongs >= capacity;
    }


    /**
     * Checks if a song meets this playlist's genre requirements.
     *
     * @param possibleSong
     *            song to check
     * @return true if the song is qualified for this playlist
     */
    public boolean isQualified(Song possibleSong) {
        return possibleSong.getGenreSet().isWithinRange(minGenreSet,
            maxGenreSet);
    }


    /**
     * Adds a song to the playlist if possible.
     *
     * @param newSong
     *            song to add
     * @return true if the song was successfully added
     */
    public boolean addSong(Song newSong) {

        if (isFull()) {
            return false;
        }

        if (!isQualified(newSong)) {
            return false;
        }

        songs[numberOfSongs] = newSong;
        numberOfSongs++;

        return true;
    }


    /**
     * Compares this playlist to another playlist.
     *
     * @param other
     *            playlist to compare with
     * @return a negative value, zero, or a positive value depending on order
     */
    @Override
    public int compareTo(Playlist other) {

        if (capacity != other.capacity) {
            return capacity - other.capacity;
        }

        if (getSpacesLeft() != other.getSpacesLeft()) {
            return getSpacesLeft() - other.getSpacesLeft();
        }

        int minCompare = minGenreSet.compareTo(other.minGenreSet);

        if (minCompare != 0) {
            return minCompare;
        }

        int maxCompare = maxGenreSet.compareTo(other.maxGenreSet);

        if (maxCompare != 0) {
            return maxCompare;
        }

        return name.compareTo(other.name);
    }


    /**
     * Returns the string representation of this playlist.
     *
     * @return string representation of the playlist
     */
    @Override
    public String toString() {

        StringBuilder str = new StringBuilder();

        str.append("Playlist: ");
        str.append(name);
        str.append(", # of songs: ");
        str.append(numberOfSongs);
        str.append(" (cap: ");
        str.append(capacity);
        str.append("), Requires: ");

        str.append("Pop:");
        str.append(minGenreSet.getPop());
        str.append("%-");
        str.append(maxGenreSet.getPop());

        str.append("%, Rock:");
        str.append(minGenreSet.getRock());
        str.append("%-");
        str.append(maxGenreSet.getRock());

        str.append("%, Country:");
        str.append(minGenreSet.getCountry());
        str.append("%-");
        str.append(maxGenreSet.getCountry());
        str.append("%");

        return str.toString();
    }


    /**
     * Determines if this playlist is equal to another object.
     *
     * @param obj
     *            object to compare
     * @return true if the playlists are equal
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false; 
        }

        Playlist other = (Playlist)obj;

        if (!name.equals(other.name) || capacity != other.capacity
            || numberOfSongs != other.numberOfSongs || !minGenreSet.equals(
                other.minGenreSet) || !maxGenreSet.equals(other.maxGenreSet)) {
            return false;
        }

        for (int i = 0; i < numberOfSongs; i++) {
            if (!songs[i].equals(other.songs[i])) {
                return false;
            }
        }

        return true;
    }


    /**
     * Gets the current number of songs in the playlist.
     *
     * @return number of songs currently stored
     */
    public int getNumberOfSongs() {
        return numberOfSongs;
    }


    /**
     * Gets the songs stored in this playlist.
     *
     * @return array of songs in this playlist
     */
    public Song[] getSongs() {
        return songs;
    }


    /**
     * Sets the playlist name.
     *
     * @param newName
     *            new playlist name
     */
    public void setName(String newName) {
        name = newName;
    }
}
