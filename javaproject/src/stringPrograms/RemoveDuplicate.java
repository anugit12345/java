package stringPrograms;

import java.util.LinkedHashSet;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s="aabbccd";
 LinkedHashSet set=new LinkedHashSet();
 for(int i=0; i<s.length(); i++)
 {
	set.add(s.charAt(i));
 }
 System.out.println(set);

	}

 }
