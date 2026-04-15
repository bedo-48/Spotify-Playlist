package dailymixes;

import student.TestCase;

/**
 * Tests for the GenreSet class.
 * 
 * @author Obed Mavungu
 * @version 2026.04.14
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
     * Tests constructor and getters.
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
     * Tests isLessThanOrEqualTo for equal sets.
     */
    public void testIsLessThanOrEqualToEqual() {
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
     * Tests isWithinRange on boundaries.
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
     * Tests compareTo when smaller.
     */
    public void testCompareToLessThan() {
        GenreSet smaller = new GenreSet(1, 1, 1);
        GenreSet bigger = new GenreSet(2, 2, 2);
        assertTrue(smaller.compareTo(bigger) < 0);
    }


    /**
     * Tests compareTo when greater.
     */
    public void testCompareToGreaterThan() {
        GenreSet bigger = new GenreSet(5, 5, 5);
        GenreSet smaller = new GenreSet(1, 1, 1);
        assertTrue(bigger.compareTo(smaller) > 0);
    }


    /**
     * Tests toString.
     */
    public void testToString1() {
        assertEquals("Pop:20 Rock:51 Country:43", set1.toString());
    }


    /**
     * Tests isWithinRange when pop is out of range.
     */
    public void testIsWithinRangePopOutOfRange() {
        GenreSet outsidePop = new GenreSet(20, 90, 43);
        assertFalse(outsidePop.isWithinRange(minSet, maxSet));
    }


    /**
     * Tests isWithinRange when values are within range.
     */
    public void testIsWithinRangeTrue1() {
        GenreSet inside = new GenreSet(20, 60, 50);
        assertTrue(inside.isWithinRange(minSet, maxSet));
    }


    /** * Tests equals with equal objects. */
    public void testEqualsEqual1() {
        assertTrue(set1.equals(set3));
    }


    /** * Tests equals with different objects. */
    public void testEqualsNotEqual1() {
        assertFalse(set1.equals(set2));
    }


    /** * Tests equals with self. */
    public void testEqualsSelf1() {
        assertTrue(set1.equals(set1));
    }


    /** * Tests equals with null. */
    public void testEqualsNull1() {
        assertFalse(set1.equals(null));
    }


    /** * Tests equals with a different type. */
    public void testEqualsDifferentType1() {
        assertFalse(set1.equals("hello"));
    }


    /** * Tests toString. */
    public void testToString() {
        assertEquals("Pop:20 Rock:51 Country:43", set1.toString());
    }


    /**
     * Tests isLessThanOrEqualTo when all values are less or equal.
     */
    public void testIsLessThanOrEqualAllTrue() {
        GenreSet a = new GenreSet(10, 20, 30);
        GenreSet b = new GenreSet(20, 30, 40);
        assertTrue(a.isLessThanOrEqualTo(b));
    }


    /**
     * Tests isLessThanOrEqualTo when pop is greater.
     */
    public void testIsLessThanOrEqualPopFalse() {
        GenreSet a = new GenreSet(50, 20, 30);
        GenreSet b = new GenreSet(20, 30, 40);
        assertFalse(a.isLessThanOrEqualTo(b));
    }


    /**
     * Tests isLessThanOrEqualTo when rock is greater.
     */
    public void testIsLessThanOrEqualRockFalse() {
        GenreSet a = new GenreSet(10, 50, 30);
        GenreSet b = new GenreSet(20, 30, 40);
        assertFalse(a.isLessThanOrEqualTo(b));
    }


    /**
     * Tests isLessThanOrEqualTo when country is greater.
     */
    public void testIsLessThanOrEqualCountryFalse() {
        GenreSet a = new GenreSet(10, 20, 50);
        GenreSet b = new GenreSet(20, 30, 40);
        assertFalse(a.isLessThanOrEqualTo(b));
    }


    /**
     * Tests when pop is below the minimum range.
     */
    public void testIsWithinRangePopBelowMin() {

        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(10, 40, 40);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when pop is above the maximum range.
     */
    public void testIsWithinRangePopAboveMax() {

        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(90, 40, 40);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests equals when pop is different.
     */
    public void testEqualsDifferentPop() {
        GenreSet a = new GenreSet(10, 20, 30);
        GenreSet b = new GenreSet(99, 20, 30);

        assertFalse(a.equals(b));
    }


    /**
     * Tests equals when rock is different.
     */
    public void testEqualsDifferentRock() {
        GenreSet a = new GenreSet(10, 20, 30);
        GenreSet b = new GenreSet(10, 99, 30);

        assertFalse(a.equals(b));
    }


    /**
     * Tests equals when country is different.
     */
    public void testEqualsDifferentCountry() {
        GenreSet a = new GenreSet(10, 20, 30);
        GenreSet b = new GenreSet(10, 20, 99);

        assertFalse(a.equals(b));
    }


    /**
     * Tests equals when all values are equal.
     */
    public void testEqualsAllSame() {
        GenreSet a = new GenreSet(10, 20, 30);
        GenreSet b = new GenreSet(10, 20, 30);

        assertTrue(a.equals(b));
    }


    /**
     * Tests equals with itself.
     */
    public void testEqualsSelf11() {
        GenreSet a = new GenreSet(10, 20, 30);

        assertTrue(a.equals(a));
    }


    /**
     * Tests equals with null.
     */
    public void testEqualsNull11() {
        GenreSet a = new GenreSet(10, 20, 30);

        assertFalse(a.equals(null));
    }


    /**
     * Tests equals with a different type.
     */
    public void testEqualsDifferentType11() {
        GenreSet a = new GenreSet(10, 20, 30);

        assertFalse(a.equals("hello"));
    }


    /**
     * Tests when pop is below minimum.
     */
    public void testIsWithinRangePopBelowMin1() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(10, 50, 50);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when pop is above maximum.
     */
    public void testIsWithinRangePopAboveMax1() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(90, 50, 50);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when rock is below minimum.
     */
    public void testIsWithinRangeRockBelowMin() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(50, 10, 50);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when rock is above maximum.
     */
    public void testIsWithinRangeRockAboveMax() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(50, 90, 50);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when country is below minimum.
     */
    public void testIsWithinRangeCountryBelowMin() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(50, 50, 10);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when country is above maximum.
     */
    public void testIsWithinRangeCountryAboveMax() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(50, 50, 90);

        assertFalse(test.isWithinRange(min, max));
    }


    /**
     * Tests when all values are within range.
     */
    public void testIsWithinRangeTrue11() {
        GenreSet min = new GenreSet(20, 20, 20);
        GenreSet max = new GenreSet(80, 80, 80);

        GenreSet test = new GenreSet(40, 50, 60);

        assertTrue(test.isWithinRange(min, max));
    }

}
