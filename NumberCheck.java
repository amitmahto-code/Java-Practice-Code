// Write a Java program that takes an integer and checks:
// - Whether the number is positive, negative, or zero.
// - Whether the number is even or odd (zero is even).

import java.util.Scanner;

public class NumberCheck {

    public static void main(String[] args) {
       try (Scanner sc  = new Scanner(System.in)){
            int no; 
            System.out.println("Enter 1 for check + or -\nEnter 2 for check number even or odd");
            int menu = sc.nextInt();
            if(menu == 1){
                System.out.println("Please Enter Number : ");
                no = sc.nextInt();
                if(no < 0){
                    System.out.println("Negative Number ");
                }else if(no == 0){
                    System.out.println("The number is zero");
                }else{
                    System.out.println("Positive Number ");
                }
            }else if(menu == 2){
                System.out.println("please Enter number");
                no = sc.nextInt();
                String result = no%2==0 ? "Number is Even":"Number is odd";
                System.out.println(result);
            }else{
                System.out.println("Please Enter a valid number");
            }
        }
    }
}