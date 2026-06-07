package patternprograms;

public class ReverseHelloPrintAsPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="Hello";
s=new StringBuilder(s).reverse().toString();
for(int i=1;i<=s.length();i++)
{
	System.out.println(s.substring(0,i));
}
	}

}
