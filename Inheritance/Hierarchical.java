package Inheritance;
class Car{
	void c() {
		System.out.println("CAR LIST");
	}
}
class Honda extends Car{
	void a() {
		System.out.println("HONDA");
	}
}
class bmw extends Car{
	void b() {
		System.out.println("BMW");
	}
}
public class Hierarchical {
public static void main(String[] args) {
	bmw g=new bmw();
	Honda h=new Honda();
	g.c();
	g.b();
	h.a();
}
}