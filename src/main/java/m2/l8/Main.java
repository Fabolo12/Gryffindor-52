package m2.l8;

import java.util.Objects;
import java.util.UUID;

public class Main {
    static void main() throws CloneNotSupportedException {
        System.out.println("Main");
        final Child child1 = new Child();
        final Child child2 = new Child();
        System.out.println("Child: " + child1);

        System.out.println(child1.hashCode() == child2.hashCode());
        System.out.println(child1.equals(child2));

        System.out.println("Child1 name: " + child1.name);
        System.out.println("Child1 hashCode: " + child1.hashCode());
        child1.name = "Child1";
        System.out.println("Child1 name: " + child1.name);
        System.out.println("Child1 hashCode: " + child1.hashCode());

        final Child clone = (Child) child1.clone();
        System.out.println("Child1 clone: " + clone);
        System.out.println("Child1 key: " + child1.key);
        System.out.println("Child1 clone: " + clone.key);

        System.out.println(child1.getClass().getName());
    }
}

class Log {
    static int log(String msg, int v) {
        System.out.println(msg);
        return v;
    }
}

class Parent {

    static {
        System.out.println("1. Parent static block");
    }

    {
        System.out.println("5. Parent instance block");
    }

    static int ps = Log.log("2. Parent static field", 1);

    int pf = Log.log("6. Parent instance field", 1);

    public Parent() {
        System.out.println("7. Parent constructor");
    }
}

class Child extends Parent implements Cloneable {

    final String key = UUID.randomUUID().toString();

    String name = "Child";

    static {
        System.out.println("3. Child static block");
    }

    {
        System.out.println("8. Child instance block");
    }

    static int ps = Log.log("4. Child static field", 1);

    int pff = Log.log("9. Child instance field", 1);

    public Child() {
        System.out.println("10. Child constructor");
    }

    @Override
    public String toString() {
        return "Child class";
    }

    @Override
    public boolean equals(final Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        final Child child = (Child) o;
        return Objects.equals(key, child.key);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}