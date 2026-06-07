package Assignment;

import java.util.ArrayList;
import java.util.Collection;

public class collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Collection co=new ArrayList<>();
co.add(40);
co.add(null);
co.add("Anu");
co.add(true);
co.remove(40);
System.out.println(co);
System.out.println(co.contains(null));
Collection coq=new ArrayList<>();
coq.add(40);
coq.add(null);
coq.add("Anu");
coq.add(true);
System.out.println(co.containsAll(coq));
System.out.println(co.size());
for(Object ob:co)
{
	System.out.println(ob);
}
	}

}
