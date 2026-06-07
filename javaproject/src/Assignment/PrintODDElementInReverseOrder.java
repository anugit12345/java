package Assignment;

public class PrintODDElementInReverseOrder {

	    public static void main(String[] args) {
	   
	    	 int[] arr = {1, 5, 6, 8, 8};

	         System.out.println("Odd elements in reverse order:");

	         for (int i = arr.length - 1; i >= 0; i--) {
	             if (arr[i] % 2 != 0) {   // odd check
	                 System.out.print(arr[i] + " ");
	             }
	     }
	    }
	    }


