package day1806;

class parent{
	void display() {
		System.out.println("Parent");
	}
}

class child extends parent{
	void display(int a) {
		super.display();
		System.out.println("Child "+a);
	}
}

class grandChild extends child{
	void display(int a) {
		super.display(a);
		System.out.println("Grand Child");
	}
}

public class MethodOverLoad {
	
	public static void main(String[] args) {
		grandChild gc = new grandChild();
		int a = 5;
		gc.display(a);
	}

}
