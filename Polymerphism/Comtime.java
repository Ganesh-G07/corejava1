package Polymerphism;
class Add{
	void A(int a) {
		System.out.println(a);
	}
	void A(int a,float b) {
		System.out.println(a+b);
	}
	void A(int a,float b,double c) {
		System.out.println(a+b+c);
	}
}
public class Comtime {
public static void main(String[] args) {
	Add g=new Add();
	g.A(7);
	g.A(7,7.7f);
	g.A(7,7.7f,7.77);
}
}
