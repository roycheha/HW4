package il.ac.tau.cs.software1.riddles.first;

import java.lang.reflect.Field;

public class B1 extends A1 {
    @Override
    protected String foo() {
        try {
            Field f = C1.class.getDeclaredField("str");
            f.setAccessible(true);
            return (String) f.get(null);
        } catch (Exception e) {
            return null;
        }
    }
}
