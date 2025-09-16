package anonymous_inner_class;
interface Sayable{
  void say();	
}
public class AnonymousDemo2 {

	public static void main(String[] args) {
		Sayable say=new Sayable() {
			
			@Override
			public void say() {
				System.out.println("Hello from Anonymous onner calss !!!");
				
			}
		};
		say.say();
	}

}
