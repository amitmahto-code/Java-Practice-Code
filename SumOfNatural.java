// Take a number n from the user and calculate the sum of numbers from 1 to n.
import java.util.Scanner;

public class SumOfNatural {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in))
        {
            System.out.print("Enter number: ");
            int a = sc.nextInt();
            int result = 0;

            if(a<=0){
                System.out.print("Enter positive number : ");
                a = sc.nextInt();
            }

            for(int i = a; i>0;i--)
            {
                result+=i;
            }
            System.out.println("Sum of number : "+result);
        }
    }
    
}
