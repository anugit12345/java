package Assignment;

public class SumOfEvenIndexElementInAnArray {
	public static void main(String[] args) {

        // Array declaration
        int[] arr = {1, 5, 6, 8, 8};

        int sum = 0; // to store sum of elements at even indices

        // Loop through array
        for (int i = 0; i < arr.length; i++) {

            // Check if index is even (0, 2, 4, ...)
            if (i % 2 == 0) {
                sum += arr[i]; // add element at even index to sum
            }
        }

        // Print final sum
        System.out.println("Sum of elements at even indices: " + sum);
    }
}
