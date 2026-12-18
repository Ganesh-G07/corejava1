package Inheritance;
class Z{
	int h=10;
	void a() {
		System.out.println("Class 1");
	}
}
class X extends Z{
	void a() {
		System.out.println(super.h);
		super.a();
	}
	void b() {
		System.out.println("class 3");
	}
}
public class superkeyword{
public static void main(String[] args) {
	X g=new X();
	g.a();
	g.b();
}
}