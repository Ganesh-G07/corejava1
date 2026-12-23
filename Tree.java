package LinkedList;
import java.util.*;
public class Tree {
public static void main(String[] args) {
	TreeSet<Integer> mark=new TreeSet<>();
	mark.add(35);
	mark.add(50);
	mark.add(80);
	mark.add(90);
	System.out.println("The First element "+mark.first());
	System.out.println("The Last element "+mark.last());
	System.out.println(mark.higher(50));
	System.out.println(mark.lower(50));
}
}
