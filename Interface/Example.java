package Interface;
interface calculater{
	double add();
	double sub();
	double mul();
	double div();
}
class Cal implements calculater{
	public double add(double a,double b) {
		return a+b;
	}
	public double sub(double a,double b) {
		return a-b;
	}
	public double mul(double a,double b) {
		return a*b;
	}
	public double div(double a,double b) {
		return a/b;
	}
}
public class Example {
public static void main(String[] args) {
	Cal a=new Cal();
	double A=a.add(2.5,5.5);
	double B=a.sub(5.4,1.4);
	double C=a.mul(5,6);
	double D=a.div(2,4);
	System.out.println(A);
	System.out.println(B);
	System.out.println(C);
	System.out.println(D);
}
}
