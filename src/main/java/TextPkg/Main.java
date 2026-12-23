package TextPkg;

class Parent {
    static void display() { System.out.println("Parent static"); }
}

class Child extends Parent {
    static void display() { System.out.println("Child static"); }
}

public class Main {
    public static void main(String[] args) {
        Child p = new Child();
        p.display(); // Output: Parent static
    }
}
