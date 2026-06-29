package day1806;

class Student{
	private int mark;
	
	public void setMark(int mark) {
		this.mark = mark;
	}
	public int getMark() {
		return mark;
	}
	public void display() {
		System.out.println(mark);
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Student s = new Student();
		s.setMark(98);
		s.display();
		System.out.println("Your mark is: "+s.getMark());

	}

}
