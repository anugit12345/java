package Assignment;

public class MaxInFirstHalf {
	 public static void main(String[] args) {
		  // Array declaration
	        int[] arr = {1, 5, 6, 8, 8};

	        // Find end index of first half
	        // length = 5 → 5/2 = 2 → first half: index 0 and 1
	        int end = arr.length / 2;

	        // Assume first element of first half is maximum
	        int max = arr[0];

	        // Loop only through first half
	        for (int i = 1; i < end; i++) {

	            // Update max if bigger value found
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }

	        // Print maximum value in the first half
	        System.out.println("Max in first half: " + max);
	    }
}
