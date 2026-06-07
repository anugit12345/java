package Assignment;

public class AverageForFirstHalfOfTheArray {
    public static void main(String[] args) {
    	 // Declare and initialize the array
        int[] arr = {1, 5, 6, 8, 8};

        // Find the ending index of the first half
        // For length 5 → 5/2 = 2, so first half = index 0,1
        int end = arr.length / 2;

        int sum = 0;   // to store sum of first-half elements
        int count = 0; // to count elements in the first half

        // Loop from index 0 to (end - 1)
        for (int i = 0; i < end; i++) {

            // Add each element to sum
            sum += arr[i];

            // Increase count
            count++;
        }

        // Calculate average (convert sum to double for decimal result)
        double average = (double) sum / count;

        // Print the final average
        System.out.println("Average of first half: " + average);
    }

}
