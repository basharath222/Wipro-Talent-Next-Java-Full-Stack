package day2106;

interface Cse{
	 void couse1();
}

interface Ece{
	 void course2();
}

class Dept implements Cse,Ece{
	public void course1() {
		System.out.println("Java ");
		System.out.println("Python ");
	}
	public void course2() {
		System.out.println("Digital Electronics ");
		System.out.println("Cmass ");
	}
}

public class Prog3 {
	
	public static void main(String[] args) {
		Dept d = new Dept();
		d.course1();
		d.course2();

	}

}
