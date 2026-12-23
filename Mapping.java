import java.util.*;
public class Mapping {
	public static void main(String[] args) {
		Map<Integer,String> a=new HashMap<>();
		a.put(101,"Ganesh");
		a.put(102,"Madhu");
		a.put(103,"Noname");
		a.put(104,"Name");
		System.out.println(a.get(101));
		System.out.println(a.containsKey(102));
		System.out.println(a.containsValue("Madhu"));
		System.out.println(a.size());
		a.remove("Ganesh");
		System.out.println(a);
	}	
}
