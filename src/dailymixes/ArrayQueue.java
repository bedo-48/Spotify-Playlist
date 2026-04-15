package dailymixes;

import queue.EmptyQueueException;
import queue.QueueInterface;

/**
 * A circular array implementation of a queue.
 *
 * @param <T>
 *            type of elements stored
 *
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class ArrayQueue<T> implements QueueInterface<T> {

    private T[] queue;
    private int dequeueIndex;
    private int enqueueIndex;
    private int size;

    /**
     * Default capacity used when creating an ArrayQueue.
     */
    public static final int DEFAULT_CAPACITY = 20;

    /**
     * Creates a default queue.
     */
    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }


    /**
     * Creates a queue with a given capacity.
     *
     * @param capacity
     *            maximum number of items
     */
    @SuppressWarnings("unchecked")
    public ArrayQueue(int capacity) {
        queue = (T[])new Object[capacity + 1];
        dequeueIndex = 0;
        enqueueIndex = 0;
        size = 0;
    }


    /**
     * Adds data to the back of the queue.
     *
     * @param data
     *            item to add
     */
    @Override
    public void enqueue(T data) {
        ensureCapacity();
        queue[enqueueIndex] = data;
        enqueueIndex = incrementIndex(enqueueIndex);
        size++;
    }


    /**
     * Removes and returns the front item.
     *
     * @return removed item
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }

        T front = queue[dequeueIndex];
        queue[dequeueIndex] = null;
        dequeueIndex = incrementIndex(dequeueIndex);
        size--;
        return front;
    }


    /**
     * Gets the front item.
     *
     * @return front item
     */
    @Override
    public T getFront() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return queue[dequeueIndex];
    }


    /**
     * Checks if queue is empty.
     *
     * @return true if empty
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }


    /**
     * Checks if queue is full.
     *
     * @return true if full
     */
    public boolean isFull() {
        return size == queue.length - 1;
    }


    /**
     * Gets current size.
     *
     * @return number of items
     */
    public int getSize() {
        return size;
    }


    /**
     * Gets length of underlying array.
     *
     * @return array length
     */
    public int getLengthOfUnderlyingArray() {
        return queue.length;
    }


    /**
     * Clears the queue.
     */
    @SuppressWarnings("unchecked")
    public void clear() {
        queue = (T[])new Object[DEFAULT_CAPACITY + 1];
        dequeueIndex = 0;
        enqueueIndex = 0;
        size = 0;
    }


    /**
     * Expands capacity if full.
     */
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (!isFull()) {
            return;
        }

        T[] newQueue = (T[])new Object[(queue.length - 1) * 2 + 1];

        for (int i = 0; i < size; i++) {
            newQueue[i] = queue[(dequeueIndex + i) % queue.length];
        }

        queue = newQueue;
        dequeueIndex = 0;
        enqueueIndex = size;
    }


    /**
     * Increments an index circularly.
     *
     * @param index
     *            old index
     * @return next index
     */
    private int incrementIndex(int index) {
        return (index + 1) % queue.length;
    }


    /**
     * Converts queue contents to array.
     *
     * @return array of queue elements
     */
    public Object[] toArray() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }

        Object[] arr = new Object[size];

        for (int i = 0; i < size; i++) {
            arr[i] = queue[(dequeueIndex + i) % queue.length];
        }

        return arr;
    }


    /**
     * Returns string representation.
     *
     * @return queue string
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder str = new StringBuilder();
        str.append("[");

        for (int i = 0; i < size; i++) {
            str.append(queue[(dequeueIndex + i) % queue.length]);
            if (i < size - 1) {
                str.append(", ");
            }
        }

        str.append("]");
        return str.toString();
    }


    /**
     * Checks equality of queues.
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

        ArrayQueue<?> other = (ArrayQueue<?>)obj;

        if (size != other.size) {
            return false;
        }

        for (int i = 0; i < size; i++) {
            Object thisObj = queue[(dequeueIndex + i) % queue.length];
            Object otherObj = other.queue[(other.dequeueIndex + i)
                % other.queue.length];

            if (!thisObj.equals(otherObj)) {
                return false;
            }
        }

        return true;
    }
}
