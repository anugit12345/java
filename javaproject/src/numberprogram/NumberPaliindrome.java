package numberprogram;

public class NumberPaliindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=11;
int rev=0;
int temp=num;
while(num>0) {
	int d=num%10;
	rev=rev*10+d;
	num=num/10;
	
}
if(rev==temp)
{
	System.out.println(temp+" is palindrome");
}
else
	System.out.println(temp+" is not palindrome");
	}

}
