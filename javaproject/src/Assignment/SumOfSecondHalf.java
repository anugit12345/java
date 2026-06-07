package Assignment;

public class SumOfSecondHalf {
	public static void main(String[] args) {

        // Array declaration
        int[] arr = {1, 5, 6, 8, 8};

        // Find starting index of second half
        // length = 5 → 5/2 = 2 → second half starts at index 2
        int start = arr.length / 2;

        int sum = 0; // to store the sum of second half

        // Loop through second half of the array
        for (int i = start; i < arr.length; i++) {
            sum += arr[i]; // add each element to sum
        }

        // Print final sum
        System.out.println("Sum of second half: " + sum);
    }
}
