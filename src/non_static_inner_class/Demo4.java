package non_static_inner_class;

class Outerr {
    int x = 15;

    class innerR {
        void print() {
            System.out.println("Creating an object in one line ");
        }
    }
}

public class Demo4 {
    public static void main(String[] args) {
       
        Outerr.innerR m = new Outerr().new innerR();
        m.print();
    }
}
