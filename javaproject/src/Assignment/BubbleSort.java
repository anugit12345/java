package Assignment;

public class BubbleSort {
	
	    public static void main(String[] args) {

	        // Input array
	        int[] arr = {5, 1, 4, 2, 8};

	        // Bubble Sort logic
	        for (int i = 0; i < arr.length - 1; i++) {  
	            // Outer loop runs n-1 times

	            for (int j = 0; j < arr.length - 1 - i; j++) {  
	                // Inner loop compares adjacent elements

	                if (arr[j] > arr[j + 1]) {  
	                    // Swap if they are in the wrong order

	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }

	        // Print sorted array
	        System.out.print("Sorted Array: ");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}

