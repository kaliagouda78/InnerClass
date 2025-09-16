package local_inner_class;
class Outer {
    private String x = "Outer class private data";

    public void doStuff() {
        String z = "local variable";  // effectively final

        class MyInner {
            public void seeOuter() {
                System.out.println("Outer x is " + x);
                System.out.println("Local variable z is : " + z);
            }
        }

        MyInner mi = new MyInner();
        mi.seeOuter();
    }
}

public class Test15 {
    public static void main(String args[]) {
        Outer out = new Outer();
        out.doStuff();
    }
}


