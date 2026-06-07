package stringPrograms;

public class AllPossibleSubStringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="aabbaac";
String output="";

for(int i=0; i<s.length(); i++)
{
	for(int j=i+1; j<=s.length(); j++)
	{
		String temp=s.substring(i, j);
		String pol=new StringBuilder(temp).reverse().toString();
		
		/*
		 * if(temp.equals(pol)) { System.out.println(temp); }//to find the polindrome
		 */
	if(temp.equals(pol) && output.length()<temp.length())
	{
	output=temp;
	}
}
	}
System.out.println(output);

}
}
