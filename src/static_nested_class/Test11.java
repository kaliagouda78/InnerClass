package static_nested_class;
class BigOuter{
	static class Inner{
		 public void go() {
			 System.out.println("Static Inner Class is Hear");
		 }
	 }
}
public class Test11 {

	public static void main(String[] args) {
		BigOuter.Inner in=new BigOuter.Inner();
		in.go();

	}

}
