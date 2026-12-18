// Create a program that accepts a string from the user and:
// 1. Prints its length.
// 2. Converts it to uppercase.
// 3. Converts it to lowercase.
// 4. Reverses the string.
// 5. Checks whether it is a palindrome.

public class StringBasic {
    public static void main(String[] args) {
        
        String text ="aba";
        System.out.println("Length of String : "+(text.length()));

        System.out.println(text.toLowerCase());

        System.out.println(text.toUpperCase());

        StringBuilder st =  new StringBuilder(text);
        String revers = st.reverse().toString();
        System.out.println(revers);

        if(revers.equalsIgnoreCase(text)){
            System.out.println("It is palindrom");
        } 

    }
    
}
