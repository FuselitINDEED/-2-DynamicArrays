/**
 * Demonstrates how to use the MyVector<T> class.
 * Adds, gets, sets, removes elements, and prints results.
 */
public class vectorDemo {

    public static void main(String[] args) {

        // Create a vector of integers
        myVector<Integer> vec = new myVector<>();

        // Add elements to the vector
        System.out.println("Adding elements 10, 20, 30, 40...");
        vec.add(10);
        vec.add(20);
        vec.add(30);
        vec.add(40);

        // Print current contents
        printVector(vec);

        // Get an element
        System.out.println("\nElement at index 2: " + vec.get(2));

        // Set an element
        System.out.println("Setting index 1 to 99...");
        vec.set(1, 99);
        printVector(vec);

        // Remove an element
        System.out.println("\nRemoving element at index 0...");
        vec.remove(0);
        printVector(vec);

        // Show final size
        System.out.println("\nFinal size of vector: " + vec.size());
    }

    /**
     * Helper method to print all elements in the vector.
     */
    private static <T> void printVector(myVector<T> vec) {
        System.out.print("Vector contents: [ ");
        for (int i = 0; i < vec.size(); i++) {
            System.out.print(vec.get(i) + " ");
        }
        System.out.println("]");
    }
}
