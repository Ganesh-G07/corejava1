import java.util.ArrayList;
public class Example {
public static void main(String[] args) {
	ArrayList<String> a=new ArrayList<>();
	a.add("Ganesh");
	a.add("Madhu");
	a.add("Noname");
	a.add("Name");
	System.out.println("Student "+a);
	System.out.println(a.get(0));
	a.set(2, "Samentha");
	System.out.println("Students "+a);
	a.remove(3);
	System.out.println("Students "+a);
	System.out.println("Size of array is "+a.size());
	System.out.println("Is that Ganesh present "+a.contains("Ganesh"));
}
}
