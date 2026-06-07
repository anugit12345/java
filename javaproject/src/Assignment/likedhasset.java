package Assignment;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class likedhasset {
	public static void main(String[] args)
	{
	TreeSet set=new TreeSet();
	set.add(13);
	set.add(90);
	//set.add('a');
	//classcastexception it homogeneious type of collection
	//set.add(null);nullpointer exception doesnt accept
	System.out.println(set.getFirst());
	System.out.println(set.getLast());
	}
}
