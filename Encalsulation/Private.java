package Encalsulation;
class std{
	private String name;
	private String roll;
	private int age;
	
	void setname(String name) {
		this.name=name;
	}
	void setroll(String roll) {
		this.roll=roll;
	}
	void setage(int age) {
		this.age=age;
	}
	String getname() {
		return name;
	}
	String getroll() {
		return roll;
	}
	int getage() {
		return age;
	}
}
public class Private {
public static void main(String[] args) {
	std a=new std();
	a.setname("Ganesh");
	a.setroll("24G01A05J6");
	a.setage(19);
	String A=a.getname();
	String B=a.getroll();
	int C=a.getage();
	System.out.println(A+"\n"+B+"\n"+C);
}
}
