/**
 * A simplified generic dynamic array similar to java.util.ArrayList.
 * Uses a 2x growth strategy when resizing.
 *
 * @param <T> the type of elements stored in the vector
 */
public class myVector<T> {

    private T[] data;      // Internal array storing elements
    private int size;      // Number of elements currently stored

    /**
     * Default constructor initializes with capacity 10.
     */
    @SuppressWarnings("unchecked")
    public myVector() {
        data = (T[]) new Object[10];
        size = 0;
    }

    /**
     * Ensures that the internal array has at least minCapacity.
     * If not, it grows the array by doubling its size until large enough.
     *
     * Amortized Complexity: O(1)
     * Worst-case Complexity: O(n) when resizing occurs
     */
    @SuppressWarnings("unchecked")
    public void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return; // Already enough capacity
        }

        // Double capacity until it meets or exceeds minCapacity
        int newCapacity = data.length * 2;
        while (newCapacity < minCapacity) {
            newCapacity *= 2;
        }

        // Create new array and copy old elements
        T[] newData = (T[]) new Object[newCapacity];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }

    /**
     * Adds an element to the end of the vector.
     *
     * Amortized Complexity: O(1)
     * Worst-case Complexity: O(n) when resizing occurs
     */
    public void add(T element) {
        ensureCapacity(size + 1);
        data[size++] = element;
    }

    /**
     * Retrieves the element at the given index.
     *
     * Complexity: O(1)
     */
    public T get(int index) {
        checkIndex(index);
        return data[index];
    }

    /**
     * Replaces the element at the given index with a new value.
     *
     * Complexity: O(1)
     */
    public void set(int index, T element) {
        checkIndex(index);
        data[index] = element;
    }

    /**
     * Removes the element at the given index and shifts elements left.
     *
     * Complexity: O(n) due to shifting
     */
    public void remove(int index) {
        checkIndex(index);

        // Shift elements left to fill the gap
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        data[size - 1] = null; // Avoid memory leak
        size--;
    }

    /**
     * Returns the number of elements stored.
     *
     * Complexity: O(1)
     */
    public int size() {
        return size;
    }

    /**
     * Helper method to validate index bounds.
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                "Index " + index + " out of bounds for size " + size
            );
        }
    }
}
