public class Swapnumber {
    public static void main(String[] args) {
        int a = 25;
        int b = 30;

        System.out.println("Value A: "+a);
        System.out.println("Value B: "+b);
        
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("After value swap");
        System.out.println("Value A: "+a);
        System.out.println("Value B: "+b);
        
    }
}
