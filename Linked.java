package LinkedList;
import java.util.*;
public class Linked {
public static void main(String[] args) {
	LinkedList<String>  play=new LinkedList<>();
	play.add("Gani");
	play.add("Ganesh");
	play.add("Name");
	play.addFirst("ADD");
	play.addLast("LAST");
	System.out.println(play);
	play.removeFirst();
	play.removeLast();
	System.out.println(play);
}
}
