package stringPrograms;

public class StringPolindrome {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			String s="mom";//mom
			String rev="";
			for(int i=s.length()-1; i>=0;i--)
			{
				char ch = s.charAt(i);
				rev=rev+ch;
			}
			if(s.equalsIgnoreCase(rev))//equals
			{
				System.out.println("String is palindrome");
			}
			else
				System.out.println("String is not palindrome");
		}
	}

