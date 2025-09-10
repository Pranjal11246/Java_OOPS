abstract class AbstractClass {
    abstract void show();
}

class MethodOverloading {
    public void read() {
        System.out.println("Reading items");
    }

    public void read(int n) {
        System.out.println("Reading item = " + n);
    }
}

class MethodOverriding extends AbstractClass {
    public void show() {
        System.out.println("Abstract method implemented in MethodOverriding");
    }

    public void method() {
        System.out.println("Processed method in MethodOverriding");
    }
}

class MethodOverriding2 extends MethodOverriding {
    public void method() {
        System.out.println("Processed method in MethodOverriding2");
    }

    public void show() {
        System.out.println("Abstract method overridden in MethodOverriding2");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();
        obj.read();
        obj.read(5);

        MethodOverriding obj2 = new MethodOverriding();
        obj2.method();
        obj2.show();

        MethodOverriding2 obj3 = new MethodOverriding2();
        obj3.method();
        obj3.show();
    }
}
