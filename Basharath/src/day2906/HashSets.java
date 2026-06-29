package day2906;
import java.util.*;
public class HashSets {

	public static void main(String[] args) {
		HashSet<Integer> h = new HashSet<>();
		h.add(10);
		h.add(107);
		h.add(102);
		h.add(108);
		h.add(104);
		System.out.println(h);
		TreeSet<Integer> h1 = new TreeSet<>();
		h1.add(10);
		h1.add(101);
		h1.add(102);
		h1.add(103);
		h1.add(104);
		System.out.println(h1);
		TreeSet<Integer> h2 = new TreeSet<>();
		h2.add(10);
		h2.add(101);
		h2.add(102);
		h2.add(103);
		h2.add(104);
		System.out.println(h2);
	}

}
