import java.util.*;

public class PascalsTriangle{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] arr = new int[m][n];

        for(int i=0 ; i<m ; i++){
            for(int j=0 ; j<=i ; j++){

                if(j==0 || j==i){
                    arr[i][j] = 1;
                }
                else{
                    arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
                }
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    sc.close(); 
    }
}