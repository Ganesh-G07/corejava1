package LinkedList;
class exp<T, V>{
	private T num;
	private V name;
	public void setValue(T num, V name) {
		this.num=num;
		this.name=name;
	}
	public T getnum() {
		return num;
	}
	public V getname() {
		return name;
	}
}
public class Genericexample {
public static void main(String[] agrs) {
	exp<Integer, String> g=new exp();
	g.setValue(420,"Ganesh");
	System.out.println("Rollno="+g.getnum()+"\tName="+g.getname());	
}
}