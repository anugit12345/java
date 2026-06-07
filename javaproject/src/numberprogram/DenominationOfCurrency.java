package numberprogram;

public class DenominationOfCurrency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=2900;
int[]notes= {2000,500,200,100,50,10,5,2,1};
for(int i=0;i<notes.length;i++)
{
	int deno=num/notes[i];
	System.out.println(notes[i]+"-"+deno);
	num=num%notes[i];
}
	}

}
