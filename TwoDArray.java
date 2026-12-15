// Create a 3 × 3 matrix and accept values from the user.

// Print:
// - The complete matrix.
// - Sum of each row.
// - Sum of each column.
// - Sum of both diagonal elements.
public class TwoDArray {
    public static void main(String[] args) {
        int a[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9},
        };
        for(int i = 0; i<a.length;i++){
            for(int j =0;j<a[i].length;j++){
                System.out.print(a[i][j]);
                
            }
            System.out.println();
        }
        for(int i = 0; i<a.length;i++){
            int sum=0;
            for(int j =0;j<a[i].length;j++){
                sum += a[i][j];
                
            }
            System.out.println("Sum of row : "+sum);
        }
        System.out.println();
        for(int i = 0; i<a.length;i++){
            int csum = 0;
            for(int j =0;j<a[i].length;j++){
                csum +=a[j][i];
                
            }
            System.out.println("Sum of column : "+csum);
        }
        System.out.println();

        int lefSum =0 ;
        int rightSum = 0;
        for(int  i =0;i<a.length;i++){
            lefSum += a[i][i];
            rightSum += a[i][(a.length-1) - i];
        }
        System.out.println("sum of leftdigonal : "+lefSum);
        System.out.println("Sum of rightdigonal : "+rightSum);

        


    }
}
