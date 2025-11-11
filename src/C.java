public class C {
    static Circle c = new Circle();

    public static void main(String[] args) {
        method1();
    }

    public static void method1() {
        method2();
    }

    public static void method2() {
        System.out.println("What is area " + c.getArea());
    }
}
