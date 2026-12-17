// Create a class named Calculator.

// Create four overloaded methods named add():
// 1. Add two integers.
// 2. Add three integers.
// 3. Add two double values.
// 4. Add one integer and one double.
// Call all four methods from main() and print their results.
/**
 * Addition
 */
class Addition {
    

    public int add(int a1,int b1){
        return a1+b1;
    }

    public int add(int a1,int b1,int c1){
        return a1+b1+c1;
    }
    public double add(double a1,double b1){
        return a1+b1;
    }
    public double add(double a1,int b1){
        return a1+b1;
    }

    
}

public class Calculator {
 public static void main(String[] args)
 {
    Addition sum = new Addition();

    double results = sum.add(4, 5);
    System.out.println("Sum of two number : "+results);
    results = sum.add(10.5, 10.5);
    System.out.println("Sum of two double number : "+results);
    results = sum.add(10, 20, 23);
    System.out.println("Sum of three  number : "+results);
    results = sum.add(10.10, 20);
    System.out.println("Sum of two number : "+results);
    


 }   
}
