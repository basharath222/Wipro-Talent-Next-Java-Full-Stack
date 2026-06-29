package day2906;
import java.util.Stack;
public class Stacks {

	public static void main(String[] args) {
		Stack <Integer> s =  new Stack<>();
		s.add(10);
		s.add(2);
		s.add(20);
		s.add(7);
		System.out.println(s);
		s.remove(1);
		System.out.println(s.pop());
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println(s.search(10));
	}

}
