// public Create an integer array containing 10 numbers.

// Write a program to calculate:
// - Sum of all elements.
// - Average of all elements.
// - Largest element.
// - Smallest element.
// Condition: Use loops. Don't use built-in sorting methods. {
    
// }

public class Arra {

    public static void main(String[] args) {
        int a[] = {10,20,30,40,50,60,70,80,90,100};
        int sum = 0;
        int avg,Largest,Smallest;
    
        for(int i =0;i<a.length;i++){
            sum += a[i];       
        }
        System.out.println("Sum of array : "+ sum);
        avg = sum/a.length;
        System.out.println("Average of array : "+avg);
        
        Largest =a[0];
        Smallest = a[0];
        for(int i =0 ;i<a.length;i++){
            if(Largest < a[i]){
                Largest =a[i];
            }
            if(Smallest > a[i]){
                Smallest = a[i];
            }
        }
        System.out.println("Largerst number : "+Largest);
        System.out.println("Smallest number : "+Smallest);
    }
}