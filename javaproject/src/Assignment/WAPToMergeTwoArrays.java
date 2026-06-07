package Assignment;

public class WAPToMergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // First array
        int[] arr1 = {1, 3, 5};

        // Second array
        int[] arr2 = {2, 4, 6};

        // Create a new array with size = arr1 length + arr2 length
        int[] merged = new int[arr1.length + arr2.length];

        int index = 0; // to keep track of position in merged array

        // Copy elements of first array into merged array
        for (int i = 0; i < arr1.length; i++) {
            merged[index] = arr1[i];
            index++;  // move to next position
        }

        // Copy elements of second array into merged array
        for (int i = 0; i < arr2.length; i++) {
            merged[index] = arr2[i];
            index++;  // move to next position
        }

        // Print the merged array
        System.out.print("Merged Array: ");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i] + " ");
        }
    }
	}


