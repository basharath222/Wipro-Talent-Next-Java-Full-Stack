package day1806;

public class Prog1 {
	int age;
	String name;
	Prog1(){
		age = 20;
		name = "Hello";
	}
	Prog1(int age, String name){
		this.age = age;
		this.name = name;
	}
	Prog1(Prog1 p){
		this.age = p.age;
		this.name = p.name;
	}
	void display() {
		System.out.println(age);
		System.out.println(name);
	}
	

	public static void main(String[] args) {
		Prog1 p1 = new Prog1();
		p1.display();
		Prog1 p2 = new Prog1(22,"Basharath");
		p2.display();
		Prog1 p3 = new Prog1(p1);
		p3.display();
	}

}
