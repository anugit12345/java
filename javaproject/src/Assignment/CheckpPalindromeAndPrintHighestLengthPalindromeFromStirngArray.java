package Assignment;

public class CheckpPalindromeAndPrintHighestLengthPalindromeFromStirngArray {
	 public static void main(String[] args) {

	        // String array input
	        String[] arr = {"level", "hello", "world", "racecar", "java", "madam"};

	        String longestPalindrome = ""; // to store longest palindrome

	        // Loop through each string in the array
	        for (String str : arr) {

	            // Check if current string is a palindrome
	            if (isPalindrome(str)) {

	                // Print the palindrome
	                System.out.println("Palindrome found: " + str);

	                // Update longest palindrome if current string is longer
	                if (str.length() > longestPalindrome.length()) {
	                    longestPalindrome = str;
	                }
	            }
	        }

	        // Print the longest palindrome
	        if (!longestPalindrome.isEmpty()) {
	            System.out.println("\nLongest Palindrome: " + longestPalindrome);
	        } else {
	            System.out.println("No palindrome found in the array.");
	        }
	    }

	    // Helper method to check palindrome
	    public static boolean isPalindrome(String str) {
	        int start = 0;
	        int end = str.length() - 1;

	        while (start < end) {
	            if (str.charAt(start) != str.charAt(end)) {
	                return false; // Not a palindrome
	            }
	            start++;
	            end--;
	        }
	        return true; // Palindrome
	    }
	    
}
