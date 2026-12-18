package Global;

public class Employee{
String name;
String clg;
int age;
Employee(String name,String clg,int age){
this.name=name;
this.clg=clg;
this.age=age;
}
void display() {
	System.out.println(name+"\n"+age+"\n"+clg);
}
public static void main(String[] args) {
	Employee a=new Employee("Ganesh","Svpp",19);
	a.display();
}
}
