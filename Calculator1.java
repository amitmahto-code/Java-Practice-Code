/*Create a calculator using the switch statement.

Requirements:
- Take two numbers.
- Take an operator (+, -, *, /, %).
- Perform the selected operation.
- Display an invalid operator message for unsupported operators.
- Handle division by zero.
Enter first number: 20
Enter operator: *
Enter second number: 5

Result: 100 */

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter First number");
            int first1 = sc.nextInt();
            System.out.println("Enter Operator");
            String op = sc.next();
            System.out.println("Enter Second Number");
            int sec = sc.nextInt();
            switch (op) {
                case "+":
                    System.out.println("First Number "+first1);
                    System.out.println("Enter operator: +");
                    System.out.println("First Number "+ sec);
                    System.out.println("Result "+ (first1+sec));
                    break;
                case "-":
                    System.out.println("First Number "+first1);
                    System.out.println("Enter operator: -");
                    System.out.println("First Number "+ sec);
                    System.out.println("Result "+ (first1-sec));
                    break;
                case "*":
                    System.out.println("First Number "+first1);
                    System.out.println("Enter operator: *");
                    System.out.println("First Number "+ sec);
                    System.out.println("Result "+ (first1*sec));
                    break;
                case "/":
                    if(sec==0){
                        System.out.println("division not possible with zero");
                    }else{
                        System.out.println("First Number "+first1);
                        System.out.println("Enter operator: /");
                        System.out.println("First Number "+ sec);
                        System.out.println("Result "+ (first1/sec));
                    }
                    break;
                case "%":
                    if(sec==0){
                        System.out.println("division not possible with zero");
                    }else{
                        System.out.println("First Number "+first1);
                        System.out.println("Enter operator: %");
                        System.out.println("First Number "+ sec);
                        System.out.println("Result "+ (first1 % sec));
                    }
                    break;

            
                default:
                    System.out.println("invalid operator");
                    break;
            }
        }
    }
}
