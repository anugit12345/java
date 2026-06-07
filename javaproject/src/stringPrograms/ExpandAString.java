package stringPrograms;

public class ExpandAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="a2b4c3a9";
for(int i=0; i<s.length();i=i+2)
{
	int count=s.charAt(i+1)-48;
	char ch=s.charAt(i);
	for(int j=1;j<=count;j++)
	{
		System.out.print(ch);
	}
}
	}

}
