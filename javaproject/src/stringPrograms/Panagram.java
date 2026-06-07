package stringPrograms;

import java.util.HashSet;

public class Panagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="the quick brown fox jumps over the lazy dog";
String s1 = s.toLowerCase();
HashSet set = new HashSet();
for(int i=0;i<s1.length();i++)
{
	char ch=s1.charAt(i);
	if(Character.isAlphabetic(ch))
	{
		set.add(ch);
	}
}
if(set.size()==26)
{
	System.out.println(s+" is panagram");
}
else
	System.out.println(s+" not panagram");
	}

}
