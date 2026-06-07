package Assignment;

public class MinInFirstHalfOfTheArray {
	 public static void main(String[] args) {

	        // Array declaration
	        int[] arr = {1, 5, 6, 8, 8};

	        // Find end index of first half
	        // length = 5 → 5/2 = 2 → first half: index 0 and 1
	        int end = arr.length / 2;

	        // Assume first element of the first half is minimum
	        int min = arr[0];

	        // Loop through only the first half
	        for (int i = 1; i < end; i++) {

	            // Update min if smaller value found
	            if (arr[i] < min) {
	                min = arr[i];
	            }
	        }

	        // Print the minimum value in the first half
	        System.out.println("Min in first half: " + min);
	    }
}
