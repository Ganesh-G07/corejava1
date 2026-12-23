package LinkedList;
class Box<T>{
	private T value;
	public void setValue(T value) {
		this.value=value;
	}
	public T getValue() {
		return value;
	}
}
public class genericclass {
public static void main(String[] args) {
	Box<Integer> b1=new Box<>();
	b1.setValue(200);
	System.out.println(b1.getValue());
}
}
