package non_static_inner_class;
class Outer5{
	private int x=200;
	class innerClass
	{
		public void display() {
			System.out.println("Inner class display mathod");
		}
		public void getValue() {
			this.display();
			System.out.println("can access outer private var :"+x);
		}
	}
	public void display() {
		System.out.println("Outer class display mathod :");
	}
}
public class Test9 {

	public static void main(String[] args) {
	Outer5.innerClass in=new Outer5().new innerClass();
	in.getValue();
	Outer5 out=new Outer5();
	out.display();

	}

}
