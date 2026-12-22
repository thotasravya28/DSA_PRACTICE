public class Main {
    public static void main(String[] args) {
        
        Calculator c1 = Calculator.getInstance();
        Calculator c2 = Calculator.getInstance();
        c1.a=1;
        c1.b=2;

        c2.a=10;
        c2.b=20;

        System.out.println(c1.sum());
        System.out.println(c2.sum());

    }
}