package non_static_inner_class;
class myOuter{
	private int x=7;
	public void makeInner() {
		myInner in=new myInner();
		System.out.println("inner y is :"+in.y);
		in.seeOuteput();
	}
	class myInner{
		private int y=15;
		public void seeOuteput() {
			System.out.println("outer x is"+x);
		}
	}
}
public class Demo3 {

	public static void main(String[] args) {
	myOuter m=new myOuter();
	m.makeInner();

	}

}
