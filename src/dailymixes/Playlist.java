package dailymixes;

/**
 * Represents a playlist with genre requirements and capacity.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class Playlist implements Comparable<Playlist> {

    private String name;
    private GenreSet minGenreSet;
    private GenreSet maxGenreSet;
    private Song[] songs;
    private int numberOfSongs;
    private int capacity;

    /**
     * Creates a Playlist.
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


    public String getName() {
        return name;
    }


    public int getCapacity() {
        return capacity;
    }


    public GenreSet getMinGenreSet() {
        return minGenreSet;
    }


    public GenreSet getMaxGenreSet() {
        return maxGenreSet;
    }


    public int getSpacesLeft() {
        return capacity - numberOfSongs;
    }


    public boolean isFull() {
        return numberOfSongs >= capacity;
    }


    /**
     * Checks if song fits genre requirements.
     */
    private boolean isQualified(Song song) {

        return song.getGenreSet().isWithinRange(minGenreSet, maxGenreSet);
    }


    /**
     * Adds a song if possible.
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
}
