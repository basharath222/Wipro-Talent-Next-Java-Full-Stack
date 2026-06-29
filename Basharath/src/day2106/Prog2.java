package day2106;

abstract class Animal{
	abstract void sound();
}
class Dog extends Animal{
	void sound() {
		System.out.println("WOW WOW");
	}
}
class Cat extends Animal{
	void sound() {
		System.out.println("Meow");
	}
}
public class Prog2 {

	public static void main(String[] args) {
		Animal d= new Dog();
		Animal c = new Cat();
		d.sound();
		c.sound();

	}

}
