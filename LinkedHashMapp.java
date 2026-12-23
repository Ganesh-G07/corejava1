package LinkedList;
import java.util.*;
public class LinkedHashMapp {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> name=new LinkedHashMap<>();
		name.put(101,  "Ganesh");
		name.put(102, "Name");
		name.put(103, "Noname");
		System.out.println(name);
		System.out.println(name.get(101));
		System.out.println("The key 103 in the List? "+name.containsKey(103));
		System.out.println("Thge Value Ganesh in the List? "+name.containsValue("Ganesh"));
		System.out.println("The size of the List is "+name.size());
		name.remove(101);
		name.replace(103, "Replaced");
		System.out.println("The list is empty? "+name.isEmpty());
		System.out.println(name);
       name.clear();
       System.out.println(name);
	}
}