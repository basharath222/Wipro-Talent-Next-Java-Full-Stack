package CollectionFrameWork;
import java.util.*;
public class Collections {

	public static void main(String[] args) {
		ArrayList<Integer> c = new ArrayList<>();
		c.add(5);
		c.add(4);
		c.add(7);
		c.add(11);
		System.out.println(c);
		c.remove(2);
		System.out.println(c);
		System.out.println(c.contains(5));
		System.out.println(c.size());
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(2);
		c1.add(9);
		c1.add(15);
		c1.add(11);
		System.out.println(c1);
		
		c.addAll(c1);
		System.out.println(c);
		//c.removeAll(c1);
		c.retainAll(c1);
		System.out.println(c);
		for(int i:c) {
			System.out.println(i);
		}
		
	}

}
