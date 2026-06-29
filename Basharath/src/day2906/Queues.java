package day2906;
import java.util.*;
public class Queues {

	public static void main(String[] args) {
		Queue <Integer> pq = new PriorityQueue<>();
		pq.add(10);
		pq.add(2);
		pq.add(20);
		pq.add(5);
		System.out.println(pq);
		System.out.println(pq.poll());
		System.out.println(pq.peek());
		
		
		Queue <Integer> pq1 = new LinkedList<>();
		pq1.add(10);
		pq1.add(2);
		pq1.add(20);
		pq1.add(5);
		System.out.println(pq1);
		System.out.println(pq1.poll());
		System.out.println(pq1.peek());
	}

}
