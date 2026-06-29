package day2906;
import java.util.Vector;
public class Vectors {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>();
		v.add(2);
		v.add(5);
		v.add(9);
		System.out.println(v);
		v.remove(1);
		System.out.println(v);
		System.out.println(v.contains(2));
		System.out.println(v.get(1));
		System.out.println(v.size());
		System.out.println(v.isEmpty());
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
	}

}
