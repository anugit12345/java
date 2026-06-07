package Assignment;

public class PrintEvenElementInReverseOrder {

	    public static void main(String[] args) {
	   
	         int[] arr = {1, 5, 6, 8, 8};

	         System.out.println("Even elements in reverse order:");

	         for (int i = arr.length - 1; i >= 0; i--) {
	             if (arr[i] % 2 == 0) {
	                 System.out.print(arr[i] + " ");
	     }
	    }
	    }}


