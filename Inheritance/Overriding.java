package Inheritance;
class A{
	void a() {
		System.out.println("Class 1");
	}
}
class B extends A{
	void a() {
		System.out.println("Class 2");
	}
	void b() {
		System.out.println("class 3");
	}
}
public class Overriding {
public static void main(String[] args) {
	B g=new B();
	g.a();
	g.b();
}
}