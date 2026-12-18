package Overloading;

public class Over {
static void Bike() {
	System.out.println("Lx100");
}
static void Bike(int a,int b) {
	System.out.println("java650");
}
static void Bike(int c,float d) {
System.out.println("Due");
}
public static void main(String[] args) {
	Bike();
	Bike(10,20);
	Bike(10,20f);
}
}