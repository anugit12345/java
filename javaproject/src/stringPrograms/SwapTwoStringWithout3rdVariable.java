package stringPrograms;

public class SwapTwoStringWithout3rdVariable {

	public static void main(String[] args) {
    String s1="Anusha";
    String s2="Yashas";
    System.out.println(s1);
    System.out.println(s2);
    System.out.println("before swapping");
    s1=s1+s2;//
    s2=s1.substring(0,s1.length()-s2.length());
    s1=s1.substring(s2.length());
    System.out.println("after swapping");
    System.out.println(s1);
    System.out.println(s2);
    
	}

}
