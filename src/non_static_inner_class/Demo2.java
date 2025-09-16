package non_static_inner_class;
class Outer1{
 int x=15;
 class inner1{
	 void display() {
		 System.out.println("Value is :"+x);
	 }
 }
}

public class Demo2 {

	public static void main(String  ...args) {
		Outer1 p2=new Outer1();
		Outer1.inner1 p3=p2.new inner1();
		p3.display();
	}

}
