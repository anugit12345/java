package arrayprograms;

public class MaxMinElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[]a= {30,2,3,60,90};
int max=a[0];
int min=a[0];
for(int i=0; i<a.length;i++)
{
	if(a[i]>max)
	{
		max=a[i];
	}
	if(a[i]<min)
	{
		min=a[i];
	}
}
System.out.println("max"+max);
System.out.println("min"+min);
	}

}
