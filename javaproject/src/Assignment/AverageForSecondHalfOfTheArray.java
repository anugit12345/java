package Assignment;

public class AverageForSecondHalfOfTheArray {

    
    public static void main(String[] args) {
    	// Declare and initialize the array
        int[] arr = {1, 5, 6, 8, 8};

        // Find starting index of the second half
        // For array length 5 → 5/2 = 2, so second half starts at index 2
        int start = arr.length / 2;

        // Variables to store sum of elements and count of elements
        int sum = 0;
        int count = 0;

        // Loop from second half start index to end of array
        for (int i = start; i < arr.length; i++) {

            // Add each element of second half to sum
            sum += arr[i];

            // Increase count for each element
            count++;
        }

        // Calculate average (typecast to double for decimal result)
        double average = (double) sum / count;

        // Print the average value
        System.out.println("Average of second half: " + average);
    }

}
