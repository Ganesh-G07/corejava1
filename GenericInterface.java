package LinkedList;
interface data<T>{
	void display(T value);
}
class Mydata<T> implements data<T>{
	public void display(T value) {
	System.out.println(value);
}
}
	public class GenericInterface {
public static void main(String[] args) {
	Mydata<Integer> ob=new Mydata<>();
	ob.display(1000);
	Mydata<String> ob1=new Mydata<>();
	ob1.display("Ganesh");
}
}
