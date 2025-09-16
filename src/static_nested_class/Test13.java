package static_nested_class;

class Outer1{
	static int x=15;
	static class Inner1{
		public static void diplay() {
			System.out.println("Static valriable value is :"+x);
		}
	}
}
public class Test13 {

	public static void main(String[] args) {
	Outer1.Inner1.diplay();

	}

}