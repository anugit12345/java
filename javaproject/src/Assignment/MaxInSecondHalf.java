package Assignment;

public class MaxInSecondHalf {
	 public static void main(String[] args) {

	        // Array declaration
	        int[] arr = {1, 5, 6, 8, 8};

	        // Find starting index of second half
	        // length = 5 → 5/2 = 2 → second half: index 2,3,4
	        int start = arr.length / 2;

	        // Assume first element of second half is the max
	        int max = arr[start];

	        // Loop from second half start till end
	        for (int i = start + 1; i < arr.length; i++) {

	            // Update max when a bigger value is found
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }

	        // Print the maximum value in the second half
	        System.out.println("Max in second half: " + max);
	    }
}
