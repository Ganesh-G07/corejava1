package Abstraction;
abstract class Animal{
	abstract void sound();
	void eat() {
		System.out.println("Animal");
	}
}
class Dog extends Animal{
	@Override
	void  sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("Cat meow");
	}
}
public class Abstract {
public static void main(String[] args) {
	Dog a=new Dog();
	a.eat();
	a.sound();
	Cat b=new Cat();
	b.sound();
	}
}
