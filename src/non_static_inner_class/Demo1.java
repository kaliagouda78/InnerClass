package non_static_inner_class;
class Outer{
	int x=15;
	class inner{
		{
			System.out.println("inner class non static block will be load");
		}
		void display() {
			System.out.println("non static field will be executed :"+x);
		}
	}
	 {
		System.out.println("outer class non static block will be load");
	}
}
public class Demo1 {
   
	public static void main(String[] args) {
		Outer dis=new Outer();
		Outer.inner p1=dis.new inner();
          p1.display();
	}

}
