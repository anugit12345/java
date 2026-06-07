package stringPrograms;

public class CountOfAlphadigitspl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="abc1234$*";
int alphaCount=0, digitCount=0, splCount=0;
 for(int i=0; i<s.length();i++)
 {
	 char ch=s.charAt(i);
	 if(ch>='0' && ch<='9')
	 {
		 digitCount++;
	 }
	 else if ((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')) {
		 alphaCount++;
	}
	 else
		 splCount++; 
 }
 System.out.println("digit:"+digitCount);
 System.out.println("alphabet:"+alphaCount);
 System.out.println("spl:"+splCount);
	}

}
