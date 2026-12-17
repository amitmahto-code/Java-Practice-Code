public class TwoDimensionalArray {

    public static void main(String[] args) {
        int num[][] = new int [3][4];

        // assigning value in arry 
        for(int i=0;i<3;i++){
            for(int j = 0;j<4;j++){
                num[i][j] = (int)(Math.random()*10);
            }
        }
        
        // Display array 
        for(int i=0;i<3;i++){
            for(int j = 0;j<4;j++){
                System.out.print(num[i][j]+" ");
            }
            System.out.println();
        }

        // second approach 
        for(int n[] : num){
            for(int m : n){
                System.out.print(m+" ");
            }
            System.out.println();
        }
        
    }
}