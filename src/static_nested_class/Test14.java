package static_nested_class;

class Outer7{
	 int x=15;
	static class Inner{
		public void diplay() {
		//	System.out.println("Static valriable value is :"+x);
		}
	}
}
public class Test14 {

	public static void main(String[] args) {
	Outer.Inner in=new Outer.Inner();
	in.diplay();

	}

}
