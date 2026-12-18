package Polymerphism;
class Animal{
	void sound() {
		System.out.println("Animal makes sounds");
	}
}
class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("dog makes-Boww Boww");
	}
}
class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("Cat makes-Meow Meow");
	}
}
public class Runtime {
public static void main(String[] args) {
	Animal a;
	a=new Animal();
	a.sound();
	a=new Dog();
	a.sound();
	a=new Cat();
	a.sound();
}
}
