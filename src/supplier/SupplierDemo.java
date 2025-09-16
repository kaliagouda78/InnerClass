package supplier;

import java.util.function.Supplier;

public class SupplierDemo {
public static void main(String[] args) {
	Supplier<String>s1=()->40+40+"nit"+40+40;
	System.out.println(s1.get());
}
}
