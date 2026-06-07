package Assignment;

public class AverageNumberInAnArray {
	public static void main(String[] args) {

        // Array declaration
        int[] arr = {1, 5, 6, 8, 8};

        int sum = 0; // to store sum of all elements

        // Loop through array to calculate sum
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i]; // add each element to sum
        }

        // Calculate average
        double average = (double) sum / arr.length; // typecast to double for decimal result

        // Print average
        System.out.println("Average of array elements: " + average);
    }
}

