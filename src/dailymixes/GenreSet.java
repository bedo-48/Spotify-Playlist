package dailymixes;

/**
 * Represents the genre composition using pop, rock,
 * and country percentages.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class GenreSet implements Comparable<GenreSet> {

    private int pop;
    private int rock;
    private int country;

    /**
     * Creates a GenreSet object.
     * 
     * @param pop
     *            pop percentage
     * @param rock
     *            rock percentage
     * @param country
     *            country percentage
     */
    public GenreSet(int pop, int rock, int country) {
        this.pop = pop;
        this.rock = rock;
        this.country = country;
    }


    /**
     * Gets the pop percentage.
     * 
     * @return pop percentage
     */
    public int getPop() {
        return pop;
    }


    /**
     * Gets the rock percentage.
     * 
     * @return rock percentage
     */
    public int getRock() {
        return rock;
    }


    /**
     * Gets the country percentage.
     * 
     * @return country percentage
     */
    public int getCountry() {
        return country;
    }


    /**
     * Checks if this GenreSet is less than or equal to another.
     * 
     * @param other
     *            the GenreSet to compare to
     * @return true if this is less than or equal
     */
    public boolean isLessThanOrEqualTo(GenreSet other) {
        return pop <= other.pop && rock <= other.rock
            && country <= other.country;
    }


    /**
     * Checks if this GenreSet is within the given range.
     * 
     * @param minGenreSet
     *            minimum GenreSet
     * @param maxGenreSet
     *            maximum GenreSet
     * @return true if within range
     */
    public boolean isWithinRange(GenreSet minGenreSet, GenreSet maxGenreSet) {

        return pop >= minGenreSet.pop && pop <= maxGenreSet.pop
            && rock >= minGenreSet.rock && rock <= maxGenreSet.rock
            && country >= minGenreSet.country && country <= maxGenreSet.country;
    }


    /**
     * Compares two GenreSets based on the sum of their values.
     * 
     * @param other
     *            the other GenreSet
     * @return comparison result
     */
    @Override
    public int compareTo(GenreSet other) {

        int thisSum = pop + rock + country;
        int otherSum = other.pop + other.rock + other.country;

        return thisSum - otherSum;
    }


    /**
     * Returns string representation of GenreSet.
     * 
     * @return string representation
     */
    @Override
    public String toString() {

        return "Pop:" + pop + " Rock:" + rock + " Country:" + country;
    }


    /**
     * Checks equality between GenreSets.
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

        GenreSet other = (GenreSet)obj;

        return pop == other.pop && rock == other.rock
            && country == other.country;
    }
}
