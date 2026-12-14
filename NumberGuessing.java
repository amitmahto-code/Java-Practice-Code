/*Create a number guessing game.

Requirements:
1. Store a secret number, for example 7.
2. Ask the user to guess the number.
3. If the guess is greater than the secret number, print "Too High".
4. If the guess is smaller, print "Too Low".
5. If the guess is correct, print "Correct Guess!".
6. Continue asking until the user guesses correctly.*/

import java.util.Scanner;

public class NumberGuessing {
    public static void main(String[] args) {
           try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter Secret number");
            int number = 7;
            int count=0;
            int guess;
            do{
                System.out.print("Guess the number: ");
                guess = sc.nextInt();
                count++;
                if(guess > number){
                    System.out.println("too high");
    
                }else if(guess < number){
                    System.out.println("too low");
                    
                }else{
                    System.out.println("Correct Guess");
                    
                }
            }while(guess != number);
            System.out.println("Total attempts "+ count);
           }   
    }
}
