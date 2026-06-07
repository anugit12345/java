package stringPrograms;

import java.util.Arrays;

public class Swap1stWordAndLastWordInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="i am sumanth";
String[]str=s.split(" ");
String temp=str[str.length-1];
str[str.length-1]=str[0];
str[0]=temp;
System.out.println(Arrays.toString(str));
	}

}
