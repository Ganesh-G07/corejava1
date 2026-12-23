package LinkedList;
import java.util.*;
public class ForLoop {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> name=new LinkedHashMap<>();
		name.put(101,  "Ganesh");
		name.put(102, "Name");
		name.put(103, "Noname");
		Object[] keys=name.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=name.get(key);
			System.out.println("Id="+key+"\tNames="+value);
		}
		for(Integer k: name.keySet()) {
			for(String j: name.values()) {
			System.out.println("Id="+k+"\tName="+j);
		}
			return;
		}
}
}