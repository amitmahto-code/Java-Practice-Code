// Write a program that accepts marks from 0 to 100 and displays the grade.
/*Marks	Grade
90–100	A
80–89	B
70–79	C
60–69	D
Below 60	Fail
Below 0 or above 100	Invalid marks*/

import java.util.Scanner;

public class Grading {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter Grade");
            int a = sc.nextInt();
            if(a<0 || a>100){
                System.out.println("Enter valid Number");
            }
            else if(a>=90){
                System.out.println("Grade A");
            }else if(a>=80){
                System.out.println("Grade B");
                
            }else if(a>=70){
                System.out.println("Grade C");
                
            }else if(a>=60){
                System.out.println("Grade D");
                
            }else{
                System.out.println("Fail");   
            }

        }
    }
}
