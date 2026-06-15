package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class test {
	
	public void sample()
	{
	
	List <String> a = new ArrayList<>();
	
	List <String> dup = new ArrayList<>();
	
	a.add("Java");
	a.add("Playwright");
	a.add("Tosca");
	System.out.println(a);
	
	a.remove(0);
	System.out.println(a);
	
	dup.addAll(a);
	
	System.out.println(dup);
	
	System.out.println(dup.lastIndexOf("Playwright"));
	
	dup.clear();

	System.out.println(dup);
	
	a.set(0, null);
	
	System.out.println(a.get(0));
	
	System.out.println(a.isEmpty());
	
	
	for(String d: a)
	{
	   System.out.println("Using for each loop:"  + d);
	}
	
	for(int i=0;i<a.size();i++)
	{
		System.out.println("using for loop:"  + a.get(i));
	}
		System.out.println(a.size());
		
		ListIterator <String> it = a.listIterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		while(it.hasPrevious())
		{
			System.out.println(it.previous());
		}
	
		
		Iterator <String> itt = a.iterator();
		while(itt.hasNext())
		{
			System.out.println(itt.next());
		}
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		test b = new test();
		
		b.sample();
	}

}
