package Assignment;

public class SumOfFirstHalf {
	public static void main(String[] args) {

        // Array declaration
        int[] arr = {1, 5, 6, 8, 8};

        // Find end index of first half
        // length = 5 → 5/2 = 2 → first half elements are at index 0 and 1
        int end = arr.length / 2;

        int sum = 0; // to store sum of first half elements

        // Loop through first half of the array
        for (int i = 0; i < end; i++) {
            sum += arr[i]; // add each element to sum
        }

        // Print final sum
        System.out.println("Sum of first half: " + sum);
    }
}
