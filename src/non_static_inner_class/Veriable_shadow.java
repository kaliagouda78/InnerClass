package non_static_inner_class;
class myOuter1{
	int x=500;
	class myInner1{
		int x=10;
		void print() {
			System.out.println("inner class veriable is  :"+x);
			System.out.println("outer class veriable is :"+myOuter1.this.x);
		}
	}
}

public class Veriable_shadow {

	public static void main(String[] args) {
		myOuter1 p1=new myOuter1();
		myOuter1.myInner1 p2=p1.new myInner1();
        p2.print();
	}

}
