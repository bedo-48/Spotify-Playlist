package dailymixes;

import student.TestCase;

/**
 * Tests for the GenreSet class.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class GenreSetTest extends TestCase {

    private GenreSet set1;
    private GenreSet set2;
    private GenreSet set3;
    private GenreSet minSet;
    private GenreSet maxSet;

    /**
     * Sets up test objects.
     */
    public void setUp() {
        set1 = new GenreSet(20, 51, 43);
        set2 = new GenreSet(25, 60, 50);
        set3 = new GenreSet(20, 51, 43);
        minSet = new GenreSet(10, 40, 30);
        maxSet = new GenreSet(30, 70, 60);
    }


    /**
     * Tests the constructor and getters.
     */
    public void testConstructorAndGetters() {
        assertEquals(20, set1.getPop());
        assertEquals(51, set1.getRock());
        assertEquals(43, set1.getCountry());
    }


    /**
     * Tests isLessThanOrEqualTo when true.
     */
    public void testIsLessThanOrEqualToTrue() {
        assertTrue(set1.isLessThanOrEqualTo(set2));
    }


    /**
     * Tests isLessThanOrEqualTo when false.
     */
    public void testIsLessThanOrEqualToFalse() {
        GenreSet bigger = new GenreSet(50, 51, 43);
        assertFalse(bigger.isLessThanOrEqualTo(set2));
    }


    /**
     * Tests isLessThanOrEqualTo when values are equal.
     */
    public void testIsLessThanOrEqualToEqualCase() {
        assertTrue(set1.isLessThanOrEqualTo(set3));
    }


    /**
     * Tests isWithinRange when true.
     */
    public void testIsWithinRangeTrue() {
        assertTrue(set1.isWithinRange(minSet, maxSet));
    }


    /**
     * Tests isWithinRange when false.
     */
    public void testIsWithinRangeFalse() {
        GenreSet outside = new GenreSet(31, 51, 43);
        assertFalse(outside.isWithinRange(minSet, maxSet));
    }


    /**
     * Tests isWithinRange on the exact boundaries.
     */
    public void testIsWithinRangeBoundary() {
        GenreSet boundary = new GenreSet(10, 70, 30);
        assertTrue(boundary.isWithinRange(minSet, maxSet));
    }


    /**
     * Tests equals with equal objects.
     */
    public void testEqualsEqual() {
        assertTrue(set1.equals(set3));
    }


    /**
     * Tests equals with different objects.
     */
    public void testEqualsNotEqual() {
        assertFalse(set1.equals(set2));
    }


    /**
     * Tests equals with self.
     */
    public void testEqualsSelf() {
        assertTrue(set1.equals(set1));
    }


    /**
     * Tests equals with null.
     */
    public void testEqualsNull() {
        assertFalse(set1.equals(null));
    }


    /**
     * Tests equals with a different type.
     */
    public void testEqualsDifferentType() {
        assertFalse(set1.equals("hello"));
    }


    /**
     * Tests compareTo for equality.
     */
    public void testCompareToEqual() {
        assertEquals(0, set1.compareTo(set3));
    }


    /**
     * Tests compareTo when this object is smaller.
     */
    public void testCompareToLessThan() {
        GenreSet smaller = new GenreSet(1, 1, 1);
        GenreSet bigger = new GenreSet(2, 2, 2);
        assertTrue(smaller.compareTo(bigger) < 0);
    }


    /**
     * Tests compareTo when this object is greater.
     */
    public void testCompareToGreaterThan() {
        GenreSet bigger = new GenreSet(5, 5, 5);
        GenreSet smaller = new GenreSet(1, 1, 1);
        assertTrue(bigger.compareTo(smaller) > 0);
    }


    /**
     * Tests toString.
     */
    public void testToString() {
        assertEquals("Pop:20 Rock:51 Country:43", set1.toString());
    }
}
