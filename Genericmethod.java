package LinkedList;

public class Genericmethod {
public static <T> void printArr(T[] arr) {
	for(T v: arr) {
		System.out.println(v);
	}
}
public static void main(String[] args) {
	Integer[] num= {10,11,12,13};
	printArr(num);
	String[] let= {"g","a","n","i"};
	printArr(let);
}
}
