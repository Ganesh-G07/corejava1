package Interface;
interface Ani{
	void sound();
	void eat();
}
class dOG implements Ani{
	public void sound() {
		System.out.println("Dog makes-Boww Boww");
	}
	public void eat() {
		System.out.println("Dog eats curdrice");
	}
}
public class Interface {
public static void main(String []args) {
dOG a=new dOG();
a.sound();
a.eat();
 }
}