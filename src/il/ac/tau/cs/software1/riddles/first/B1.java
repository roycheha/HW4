package il.ac.tau.cs.software1.riddles.first;


public class B1 extends A1 {
    @Override
    public String foo() {
        C1 c = new C1();
        String str = c.foo();
        return str.substring(0, str.length() - 1);
    }
}
