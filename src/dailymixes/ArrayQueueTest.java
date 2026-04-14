package dailymixes;

import queue.EmptyQueueException;
import student.TestCase;

/**
 * Tests for the ArrayQueue class.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class ArrayQueueTest extends TestCase {

    private ArrayQueue<String> queue;
    private ArrayQueue<String> sameQueue;
    private ArrayQueue<String> differentQueue;

    /**
     * Sets up test objects.
     */
    public void setUp() {
        queue = new ArrayQueue<String>(3);
        sameQueue = new ArrayQueue<String>(3);
        differentQueue = new ArrayQueue<String>(3);
    }


    /**
     * Tests a new queue.
     */
    public void testConstructor() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.getSize());
        assertEquals(4, queue.getLengthOfUnderlyingArray());
    }


    /**
     * Tests enqueue and getFront.
     */
    public void testEnqueueAndGetFront() {
        queue.enqueue("A");
        queue.enqueue("B");

        assertFalse(queue.isEmpty());
        assertEquals(2, queue.getSize());
        assertEquals("A", queue.getFront());
    }


    /**
     * Tests dequeue.
     */
    public void testDequeue() {
        queue.enqueue("A");
        queue.enqueue("B");

        assertEquals("A", queue.dequeue());
        assertEquals(1, queue.getSize());
        assertEquals("B", queue.getFront());
    }


    /**
     * Tests getFront on empty queue.
     */
    public void testGetFrontEmpty() {
        Exception exception = null;

        try {
            queue.getFront();
        }
        catch (EmptyQueueException e) {
            exception = e;
        }

        assertNotNull(exception);
    }


    /**
     * Tests dequeue on empty queue.
     */
    public void testDequeueEmpty() {
        Exception exception = null;

        try {
            queue.dequeue();
        }
        catch (EmptyQueueException e) {
            exception = e;
        }

        assertNotNull(exception);
    }


    /**
     * Tests toArray.
     */
    public void testToArray() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        Object[] arr = queue.toArray();

        assertEquals(3, arr.length);
        assertEquals("A", arr[0]);
        assertEquals("B", arr[1]);
        assertEquals("C", arr[2]);
    }


    /**
     * Tests toArray on empty queue.
     */
    public void testToArrayEmpty() {
        Exception exception = null;

        try {
            queue.toArray();
        }
        catch (EmptyQueueException e) {
            exception = e;
        }

        assertNotNull(exception);
    }


    /**
     * Tests toString with elements.
     */
    public void testToStringNonEmpty() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("[A, B, C]", queue.toString());
    }


    /**
     * Tests toString when empty.
     */
    public void testToStringEmpty() {
        assertEquals("[]", queue.toString());
    }


    /**
     * Tests equals when queues are equal.
     */
    public void testEqualsTrue() {
        queue.enqueue("A");
        queue.enqueue("B");

        sameQueue.enqueue("A");
        sameQueue.enqueue("B");

        assertTrue(queue.equals(sameQueue));
    }


    /**
     * Tests equals when queues are different.
     */
    public void testEqualsFalse() {
        queue.enqueue("A");
        queue.enqueue("B");

        differentQueue.enqueue("A");
        differentQueue.enqueue("C");

        assertFalse(queue.equals(differentQueue));
    }


    /**
     * Tests equals with null and another type.
     */
    public void testEqualsOtherCases() {
        assertFalse(queue.equals(null));
        assertFalse(queue.equals("hello"));
    }


    /**
     * Tests clear.
     */
    public void testClear() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.getSize());
        assertEquals("[]", queue.toString());
    }


    /**
     * Tests wrap-around behavior.
     */
    public void testWrapAround() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("A", queue.dequeue());
        queue.enqueue("D");

        Object[] arr = queue.toArray();
        assertEquals("B", arr[0]);
        assertEquals("C", arr[1]);
        assertEquals("D", arr[2]);
    }


    /**
     * Tests capacity expansion.
     */
    public void testEnsureCapacity() {
        ArrayQueue<String> smallQueue = new ArrayQueue<String>(2);

        smallQueue.enqueue("A");
        smallQueue.enqueue("B");

        assertEquals(3, smallQueue.getLengthOfUnderlyingArray());

        smallQueue.enqueue("C");

        assertEquals(5, smallQueue.getLengthOfUnderlyingArray());
        assertEquals(3, smallQueue.getSize());
        assertEquals("[A, B, C]", smallQueue.toString());
    }


    /**
     * Tests the default constructor.
     */
    public void testDefaultConstructor() {
        ArrayQueue<String> defaultQueue = new ArrayQueue<String>();

        assertTrue(defaultQueue.isEmpty());
        assertEquals(0, defaultQueue.getSize());
        assertEquals(ArrayQueue.DEFAULT_CAPACITY + 1, defaultQueue
            .getLengthOfUnderlyingArray());
    }


    /**
     * Tests equals when queue sizes are different.
     */
    public void testEqualsDifferentSizes() {
        queue.enqueue("A");
        queue.enqueue("B");

        sameQueue.enqueue("A");

        assertFalse(queue.equals(sameQueue));
    }
}
